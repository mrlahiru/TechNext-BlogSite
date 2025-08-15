import { Injectable } from '@angular/core';
import { ApiConfig, CheckRequest, PlagiarismResult, SourceMatch } from '../types/plagiarism.types';

@Injectable({
  providedIn: 'root'
})
export class PlagiarismServiceService {

  private apiConfig: ApiConfig | null = null;

  setApiConfig(config: ApiConfig) {
    this.apiConfig = config;
  }

  async checkPlagiarism(request: CheckRequest): Promise<PlagiarismResult> {
    if (!this.apiConfig) {
      throw new Error('API configuration not set');
    }

    const startTime = Date.now();

    // Simulate API delay
    await this.delay(2000 + Math.random() * 3000);

    const sources = await this.generateMockSources(request);
    const similarityScore = this.calculateOverallSimilarity(sources);

    return {
      id: this.generateId(),
      originalText: request.text,
      similarityScore,
      sources,
      summary: this.generateSummary(similarityScore, sources.length),
      timestamp: new Date(),
      wordCount: request.text.split(' ').length,
      processingTime: Date.now() - startTime,
      status: 'completed',
    };
  }

  private async generateMockSources(request: CheckRequest): Promise<SourceMatch[]> {
    const sources: SourceMatch[] = [];

    if (request.options.includeCopyleaks) {
      sources.push(
        {
          id: this.generateId(),
          url: 'https://example-academic-paper.com',
          title: 'Academic Research on Climate Change Effects',
          similarityPercentage: 15 + Math.random() * 20,
          matchedText: request.text.substring(0, 100) + '...',
          source: 'copyleaks',
        },
        {
          id: this.generateId(),
          url: 'https://scholarly-article.edu',
          title: 'Environmental Studies Journal',
          similarityPercentage: 8 + Math.random() * 15,
          matchedText: request.text.substring(50, 150) + '...',
          source: 'copyleaks',
        }
      );
    }

    if (request.options.includeChatGPT) {
      sources.push({
        id: this.generateId(),
        url: 'AI-Generated Content Detection',
        title: 'ChatGPT Pattern Analysis',
        similarityPercentage: 5 + Math.random() * 25,
        matchedText: 'AI-generated content patterns detected',
        source: 'chatgpt',
      });
    }

    if (request.options.includeInternet) {
      sources.push({
        id: this.generateId(),
        url: 'https://wikipedia.org/article',
        title: 'Wikipedia Article Match',
        similarityPercentage: 12 + Math.random() * 18,
        matchedText: request.text.substring(25, 125) + '...',
        source: 'web',
      });
    }

    return sources;
  }

  private calculateOverallSimilarity(sources: SourceMatch[]): number {
    if (sources.length === 0) return 0;

    const totalSimilarity = sources.reduce((sum, source) => sum + source.similarityPercentage, 0);
    return Math.min(Math.round(totalSimilarity / sources.length), 100);
  }

  private generateSummary(score: number, sourceCount: number): string {
    if (score < 15) {
      return `Content appears to be original with minimal similarity (${score}%) across ${sourceCount} sources.`;
    } else if (score < 30) {
      return `Moderate similarity detected (${score}%) across ${sourceCount} sources. Review recommended.`;
    } else {
      return `High similarity detected (${score}%) across ${sourceCount} sources. Significant revision needed.`;
    }
  }

  private generateId(): string {
    return Math.random().toString(36).substring(2) + Date.now().toString(36);
  }

  private delay(ms: number): Promise<void> {
    return new Promise(resolve => setTimeout(resolve, ms));
  }
}
