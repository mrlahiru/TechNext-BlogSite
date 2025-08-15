import { Component } from '@angular/core';
import { PlagiarismServiceService } from '../../Services/plagiarism-service.service';
import { ApiConfig, CheckRequest, PlagiarismResult } from '../../types/plagiarism.types';
import jsPDF from 'jspdf';
import { PlagiarismBridgeService } from '../../Services/plagiarism-bridge.service';


@Component({
  selector: 'app-plagiarism-checker',
  standalone: false,
  templateUrl: './plagiarism-checker.component.html',
  styleUrl: './plagiarism-checker.component.css'
})
export class PlagiarismCheckerComponent {

  text = '';
  isLoading = false;
  result: PlagiarismResult | null = null;

  // Example config - replace with actual user input or saved config
  apiConfig: ApiConfig = {
    chatgptApiKey: 'YOUR_CHATGPT_API_KEY',
    copyleaksApiKey: 'YOUR_COPYLEAKS_API_KEY',
    copyleaksEmail: 'mr.lahirusuneth@gmail.com',
  };

  options = {
    includeChatGPT: true,
    includeCopyleaks: true,
    includeInternet: true,
    sensitivity: 'medium' as const,
  };

  constructor(private plagiarismService: PlagiarismServiceService,private bridgeService: PlagiarismBridgeService) {

    this.bridgeService.text$.subscribe((newText) => {
      this.text = newText;
      this.result = null; // Reset previous result
    });
  }


  async checkPlagiarism() {
    if (!this.text.trim()) return;

    this.isLoading = true;
    this.result = null;

    this.plagiarismService.setApiConfig(this.apiConfig);

    const request: CheckRequest = {
      text: this.text.trim(),
      options: this.options,
    };

    try {
      this.result = await this.plagiarismService.checkPlagiarism(request);
    } catch (err) {
      console.error('Plagiarism check failed:', err);
    } finally {
      this.isLoading = false;
    }
  }

  exportAsPDF() {
    if (!this.result) return;

    const doc = new jsPDF();

    doc.setFontSize(18);
    doc.text('Plagiarism Check Report', 14, 20);

    doc.setFontSize(12);
    doc.text(`Similarity Score: ${this.result.similarityScore}%`, 14, 35);
    doc.text(`Words: ${this.result.wordCount}`, 14, 45);
    doc.text(`Processing Time: ${this.result.processingTime} ms`, 14, 55);
    doc.text(`Sources Matched: ${this.result.sources.length}`, 14, 65);
    doc.text(`Checked At: ${new Date(this.result.timestamp).toLocaleString()}`, 14, 75);

    doc.setFontSize(14);
    doc.text('Matched Sources:', 14, 90);

    let y = 100;
    this.result.sources.forEach((src, index) => {
      doc.setFontSize(12);
      doc.text(`${index + 1}. ${src.title}`, 14, y);
      y += 7;
      doc.text(`   Similarity: ${src.similarityPercentage}%`, 14, y);
      y += 7;
      doc.text(`   URL: ${src.url}`, 14, y);
      y += 10;

      if (y > 270) {
        doc.addPage();
        y = 20;
      }
    });

    doc.save('plagiarism_report.pdf');
  }

  ngOnInit(): void {
    const savedText = localStorage.getItem('plagiarismText');
    if (savedText) {
      this.text = savedText;
    }

}
}
