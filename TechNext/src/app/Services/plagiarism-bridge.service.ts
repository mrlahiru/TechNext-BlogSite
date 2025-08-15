import { Injectable } from '@angular/core';
import { BehaviorSubject } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class PlagiarismBridgeService {

  private textSource = new BehaviorSubject<string>('');
  text$ = this.textSource.asObservable();

  setText(text: string) {
    this.textSource.next(text);
  }}
