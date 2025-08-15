import { Component, OnInit } from '@angular/core';
import { ArticalResponse, ArticalService, GetReaderResponseDTO, StandardResponse2 } from '../../Services/artical.service';
import Swal from 'sweetalert2';
import { Router } from '@angular/router';

@Component({
  selector: 'app-manage-articals',
  standalone: false,
  templateUrl: './manage-articals.component.html',
  styleUrl: './manage-articals.component.css'
})
export class ManageArticalsComponent implements OnInit {

  articals: ArticalResponse[] = [];
  errorMsg = '';
  writerDetails: { [writerId: number]: any } = {};

  expandedIndex: number | null = null;

  searchTerm: string = '';
  sortColumn: string = '';
  sortDirection: 'asc' | 'desc' = 'asc';

  currentPage: number = 1;
  pageSize: number = 5;

  selectedArtical: any;

  constructor(private articalService: ArticalService, private router: Router) {}

  ngOnInit(): void {
    this.loadArticals();
  }

  getSortIcon(column: string): string {
    if (this.sortColumn !== column) {
      return 'bi bi-arrow-down-up';
    }
    return this.sortDirection === 'asc' ? 'bi bi-arrow-up' : 'bi bi-arrow-down';
  }

  loadArticals(): void {
    this.articalService.getArticals().subscribe({
      next: (data) => {
        this.articals = data;
        const uniqueWriterIds = [...new Set(data.map(a => a.writerId))];
        uniqueWriterIds.forEach(id => this.fetchWriterById(id));
      },
      error: (err) => (this.errorMsg = err.message || 'Failed to load articles'),
    });
  }

  storeCombinedContent(artical: ArticalResponse): void {
    const combinedContent =
      `${artical.description || ''}\n\n` +
      `${artical.paragraph1 || ''}\n\n` +
      `${artical.paragraph2 || ''}\n\n` +
      `${artical.paragraph3 || ''}`;

    localStorage.setItem('combinedContent', combinedContent);

    // Optional: navigate or notify
    console.log('Stored content:', combinedContent);
  }

  getCombinedContent(articalId: number): void {
    this.articalService.getCombinedContent(articalId).subscribe({
      next: (response) => {
        if (response.code === 200 && response.data) {
          localStorage.setItem('plagiarismText', response.data);
          console.log('Combined content saved to localStorage.');

          // ✅ Show success message and navigate
          Swal.fire({
            title: 'Content Stored',
            text: 'Plagiarism content is saved. Redirecting...',
            icon: 'success',
            timer: 1500,
            showConfirmButton: false
          }).then(() => {
            this.router.navigate(['/plagiarismChecker']);
          });

        } else {
          console.warn('No content found.');
          Swal.fire('No Content', 'No content available for plagiarism check.', 'info');
        }
      },
      error: (err) => {
        console.error('Error fetching combined content:', err);
        Swal.fire('Error', 'Failed to fetch content.', 'error');
      }
    });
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
      }
    });
  }

  get filteredArticals(): ArticalResponse[] {
    if (!this.searchTerm.trim()) return this.articals;
    const term = this.searchTerm.toLowerCase();
    return this.articals.filter(a =>
      a.title.toLowerCase().includes(term) ||
      a.description.toLowerCase().includes(term) ||
      a.paragraph1.toLowerCase().includes(term) ||
      a.paragraph2.toLowerCase().includes(term) ||
      a.paragraph3.toLowerCase().includes(term)
    );
  }

  sortBy(column: string): void {
    if (this.sortColumn === column) {
      this.sortDirection = this.sortDirection === 'asc' ? 'desc' : 'asc';
    } else {
      this.sortColumn = column;
      this.sortDirection = 'asc';
    }
    this.currentPage = 1;
  }

  get sortedArticles(): ArticalResponse[] {
    const sorted = [...this.filteredArticals];
    if (!this.sortColumn) return sorted;
    sorted.sort((a, b) => {
      const aVal = (a as any)[this.sortColumn];
      const bVal = (b as any)[this.sortColumn];

      if (aVal == null) return 1;
      if (bVal == null) return -1;

      if (typeof aVal === 'string' && typeof bVal === 'string') {
        return this.sortDirection === 'asc' ? aVal.localeCompare(bVal) : bVal.localeCompare(aVal);
      }

      return this.sortDirection === 'asc' ? (aVal < bVal ? -1 : 1) : (aVal > bVal ? -1 : 1);
    });

    return sorted;
  }

  get totalPages(): number {
    return Math.ceil(this.sortedArticles.length / this.pageSize);
  }

  get paginatedArticles(): ArticalResponse[] {
    const start = (this.currentPage - 1) * this.pageSize;
    return this.sortedArticles.slice(start, start + this.pageSize);
  }

  changePage(page: number): void {
    if (page >= 1 && page <= this.totalPages) {
      this.currentPage = page;
    }
  }

  nextPage(): void {
    if (this.currentPage < this.totalPages) {
      this.currentPage++;
    }
  }

  prevPage(): void {
    if (this.currentPage > 1) {
      this.currentPage--;
    }
  }

  openDetailModal(article: ArticalResponse): void {
    this.selectedArtical = article;
  }

  closeDetailModal(): void {
    this.selectedArtical = null;
  }

  activateArtical(articalId: number): void {
    Swal.fire({
      title: 'Are you sure?',
      text: 'Do you want to activate this article?',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, activate it!',
      cancelButtonText: 'Cancel'
    }).then((result) => {
      if (result.isConfirmed) {
        this.articalService.activateArtical(articalId).subscribe({
          next: () => {
            Swal.fire('Activated!', 'The article has been activated.', 'success');
            this.loadArticals();
          },
          error: () => {
            Swal.fire('Error!', 'Failed to activate the article.', 'error');
          }
        });
      }
    });
  }


  deactivateArtical(articalId: number): void {
    Swal.fire({
      title: 'Are you sure?',
      text: 'Do you want to deactivate this article?',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonText: 'Yes, deactivate it!',
      cancelButtonText: 'Cancel'
    }).then((result) => {
      if (result.isConfirmed) {
        this.articalService.deactivateArtical(articalId).subscribe({
          next: () => {
            Swal.fire('Deactivated!', 'The article has been deactivated.', 'success');
            this.loadArticals();
          },
          error: () => {
            Swal.fire('Error!', 'Failed to deactivate the article.', 'error');
          }
        });
      }
    });
  }

  deleteArtical(govAppId: number) {
    Swal.fire({
      title: 'Are you sure?',
      text: 'You won’t be able to revert this!',
      icon: 'warning',
      showCancelButton: true,
      confirmButtonColor: '#d33',
      cancelButtonColor: '#3085d6',
      confirmButtonText: 'Yes, delete it!'
    }).then((result) => {
      if (result.isConfirmed) {
        this.articalService.deleteArtical(govAppId).subscribe(() => {
          Swal.fire(
            'Deleted!',
            'Artical has been deleted.',
            'success'
          );
          this.ngOnInit(); // Refresh list
        }, error => {
          console.error('Error deleting Application:', error);
          Swal.fire('Error!', 'Failed to delete Application .', 'error');
        });
      }
    });
  }

}
