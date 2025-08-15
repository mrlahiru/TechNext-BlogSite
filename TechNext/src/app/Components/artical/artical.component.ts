import { Component, OnInit } from '@angular/core';
import {
  ArticalService,
  ArticalResponse,
  LoginResponseDTO,
  GetReaderResponseDTO,
  StandardResponse2,
  CommentDTO,
  Comment,
  likecount
} from '../../Services/artical.service';
import Swal from 'sweetalert2';

@Component({
  selector: 'app-artical',
  standalone: false,
  templateUrl: './artical.component.html',
  styleUrls: ['./artical.component.css'],
})
export class ArticalComponent implements OnInit {
  articals: ArticalResponse[] = [];
  originalArticals: ArticalResponse[] = []; // keep original unfiltered list
  article?: ArticalResponse;
  errorMsg = '';
  isLoading = true;
  expandedArticleId: number | null = null;

  writerDetails: { [writerId: number]: any } = {};
  comments: { [key: number]: Comment[] } = {};
  newComment: { [key: number]: CommentDTO } = {};
  visibleComments: Set<number> = new Set();

  searchTerm: string = '';

  constructor(private articalService: ArticalService) {}

  ngOnInit(): void {
    this.loadArticals();
  }

  loadArticals(): void {
    this.articalService.getArticals().subscribe({
      next: (data) => {
        this.articals = data;
        this.originalArticals = [...data];
        const uniqueWriterIds = [...new Set(data.map((a) => a.writerId))];
        uniqueWriterIds.forEach((id) => this.fetchWriterById(id));
        this.isLoading = false;
      },
      error: (err) => {
        this.errorMsg = err.message || 'Failed to load articles';
        this.isLoading = false;
      },
    });
  }

  trackByArticalId(index: number, item: ArticalResponse): number {
    return item.articalId!;
  }

  fetchWriterById(writerId: number): void {
    this.articalService.getReaderByLoginId2(writerId).subscribe({
      next: (response: StandardResponse2<GetReaderResponseDTO[]>) => {
        if (response.code === 200 && response.data?.length) {
          this.writerDetails[writerId] = response.data[0];
        }
      },
      error: () => {
        console.warn(`Failed to fetch writer with ID: ${writerId}`);
      },
    });
  }

  getArticleDetails(id: number): void {
    this.isLoading = true;
    this.articalService.seeMoreDetails(id).subscribe({
      next: (response: StandardResponse2<ArticalResponse[]>) => {
        this.article = response.data[0];
        this.expandedArticleId = id;
        this.isLoading = false;
      },
      error: () => {
        this.errorMsg = 'Failed to load article.';
        this.isLoading = false;
      },
    });
  }

  likeArtical(id: number): void {
    this.articalService.likeArtical(id).subscribe({
      next: () => {
        const index = this.articals.findIndex((a) => a.articalId === id);
        if (index !== -1 && !this.articals[index].likedByCurrentUser) {
          this.articals[index].likedByCurrentUser = true;
          this.articals[index].likes += 1;
        }

        Swal.fire({
          icon: 'success',
          title: 'Liked!',
          text: 'Your like has been recorded.',
          timer: 1500,
          showConfirmButton: false,
        });
      },
      error: (err) => {
        const index = this.articals.findIndex((a) => a.articalId === id);

        if (err.status === 409 && index !== -1) {
          // Consider this a success too
          this.articals[index].likedByCurrentUser = true;

          Swal.fire({
            icon: 'success',
            title: 'Liked!',
            text: 'Your like has been recorded.',
            timer: 1500,
            showConfirmButton: false,
          });
        } else {
          Swal.fire({
            icon: 'error',
            title: 'Error',
            text: 'Something went wrong. Please try again.',
            timer: 1500,
            showConfirmButton: false,
          });
        }
      },
    });
  }


  toggleComments(id: number): void {
    if (this.visibleComments.has(id)) {
      this.visibleComments.delete(id);
    } else {
      this.articalService.getComments(id).subscribe((res) => {
        this.comments[id] = res;
        this.visibleComments.add(id);
        this.initNewComment(id);
      });
    }
  }

  initNewComment(id: number) {
    if (!this.newComment[id]) {
      this.newComment[id] = { userName: '', content: '' };
    }
  }

  getCommentCount(articalId: number): number {
    return this.comments[articalId]?.length || 0;
  }

  submitComment(id: number): void {
    const dto = this.newComment[id];
    if (dto?.userName && dto?.content) {
      this.articalService.commentArtical(id, dto).subscribe(() => {
        this.articalService.getComments(id).subscribe((res) => {
          this.comments[id] = res;
          this.newComment[id] = { userName: '', content: '' };
        });
      });
    } else {
      Swal.fire('Error', 'Please fill both name and comment', 'warning');
    }
  }

  searchArticles(): void {
    if (!this.searchTerm.trim()) {
      this.articals = [...this.originalArticals];
      return;
    }

    const termLower = this.searchTerm.toLowerCase();

    this.articals = this.originalArticals.filter(a =>
      a.title?.toLowerCase().includes(termLower)
    );
  }


}
