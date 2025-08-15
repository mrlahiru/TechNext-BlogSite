import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map, throwError } from 'rxjs';

// Interfaces for your data models
export interface Artical {
  articalId?: number;
  title: string;
  description: string;
  paragraph1: string;
  paragraph2: string;
  paragraph3: string;
  articalImage?: File;
  articalImage2?: File;
  articalImage3?: File;
  activeState: boolean;
  writerId: number;
  articalImageRe?: string;
  articalImage2Re?: string;
  articalImage3Re?: string;
}

export interface GetReaderResponseDTO {
  fullName: string;
  email: string;
  profileImageBase64?: string;  // Base64 image string from backend
  activeState: boolean;
}

export interface ArticalResponse {
  articalId?: number;
  title: string;
  description: string;
  paragraph1: string;
  paragraph2: string;
  paragraph3: string;
  articalImageBase64?: string;
  articalImage2Base64?: string;
  articalImage3Base64?: string;
  activeState: boolean;
  createdDate?: string;
  writerId: number;
  likes: number;  // <--- Add this property
  likedByCurrentUser: boolean; // ✅ New field

}

export interface LoginResponseDTO {
  userId: number;
  email: string;
  userType: string;
  fullName: string;
  activeState: boolean;
  profileImageBase64?: string;
}

// Generic Standard API Response
export interface StandardResponse<T> {
  code: number;
  message: string;
  data: T;
}

export interface StandardResponseget<T> {
  code: number;
  message: string;
  data: T;
}

export interface StandardResponse2<T> {
  code: number;
  message: string;
  data: T;
}

// Comment DTO interface (optional)
export interface CommentDTO {
  userName: string;
  content: string;
}

export interface Comment {
  id: number;
  userName: string;
  content: string;
  createdDate: string;
}

export interface likecount {
  likecount:number;
}

@Injectable({
  providedIn: 'root',
})
export class ArticalService {
  private baseUrl = 'http://localhost:8087/api/v1/artical';
  private baseUrl2 = 'http://localhost:8087/api/v1/reader';

  constructor(private http: HttpClient) {}

  /**
   * Add a new article with optional images.
   */
  addArtical(artical: Artical): Observable<any> {
    const formData = new FormData();

    formData.append('title', artical.title);
    formData.append('description', artical.description);
    formData.append('paragraph1', artical.paragraph1);
    formData.append('paragraph2', artical.paragraph2);
    formData.append('paragraph3', artical.paragraph3);
    if (artical.articalImage) formData.append('articalImage', artical.articalImage);
    if (artical.articalImage2) formData.append('articalImage2', artical.articalImage2);
    if (artical.articalImage3) formData.append('articalImage3', artical.articalImage3);
    formData.append('activeState', String(artical.activeState));
    formData.append('writerId', artical.writerId.toString());

    return this.http.post<any>(`${this.baseUrl}/save`, formData);
  }

  /**
   * Fetch all articles.
   */
  getArticals(): Observable<ArticalResponse[]> {
    return this.http
      .get<StandardResponse<ArticalResponse[]>>(`${this.baseUrl}/allArticals`)
      .pipe(
        map((resp) => {
          if (resp.code !== 200) {
            throw new Error(`Server returned code ${resp.code}: ${resp.message}`);
          }
          return resp.data;
        })
      );
  }

  /**
   * Get LoginResponseDTO list by loginId.
   */
  getReaderByLoginId(loginId: number): Observable<StandardResponse<LoginResponseDTO[]>> {
    return this.http.get<StandardResponse<LoginResponseDTO[]>>(
      `${this.baseUrl}/getReaderByLogin/${loginId}`
    );
  }

  /**
   * Get reader details by readerId.
   */
  getReaderByLoginId2(readerId: number): Observable<StandardResponse2<GetReaderResponseDTO[]>> {
    return this.http.get<StandardResponse2<GetReaderResponseDTO[]>>(
      `${this.baseUrl2}/getReaderDetails/${readerId}`
    );
  }

  /**
   * Get detailed info about an article by ID.
   */
  seeMoreDetails(articalId: number): Observable<StandardResponse<ArticalResponse[]>> {
    return this.http.get<StandardResponse<ArticalResponse[]>>(
      `${this.baseUrl}/seeMoreDetails/${articalId}`
    );
  }

  /**
   * Activate an article by ID.
   */
  activateArtical(articalId: number): Observable<any> {
    return this.http.put<any>(`${this.baseUrl}/activate_artical/${articalId}`, {});
  }

  deactivateArtical(articalId: number): Observable<any> {
    return this.http.put<any>(`${this.baseUrl}/deactivate_artical/${articalId}`, {});
  }

  /**
   * Get combined content string for an article by ID.
   */
  getCombinedContent(articalId: number): Observable<StandardResponseget<string>> {
    return this.http.get<StandardResponseget<string>>(
      `${this.baseUrl}/getCombinedContent/${articalId}`
    );
  }


  likeArtical(articalId: number): Observable<any> {
    const userId = localStorage.getItem('user_id');

    if (!userId) {
      // Optionally handle missing userId gracefully before making the HTTP call
      return throwError(() => new Error('User ID not found in localStorage'));
    }

    // Construct URL with query param userId
    const url = `${this.baseUrl}/${articalId}/likenew?userId=${encodeURIComponent(userId)}`;

    return this.http.post(url, {});
  }

  commentArtical(id: number, dto: CommentDTO): Observable<any> {
    return this.http.post(`${this.baseUrl}/${id}/comment`, dto);
  }

  getComments(id: number): Observable<Comment[]> {
    return this.http.get<Comment[]>(`${this.baseUrl}/${id}/comments`);
  }

  getLikeCount(articalId: number): Observable<likecount> {
    return this.http.get<likecount>(`${this.baseUrl}/count/${articalId}`);
  }

  deleteArtical(applicationId: number): Observable<any> {
    return this.http.delete(`${this.baseUrl}/delete-artical/${applicationId}`);
  }



}
