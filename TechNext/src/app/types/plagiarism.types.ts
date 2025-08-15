export interface ApiConfig {
  chatgptApiKey: string;
  copyleaksApiKey: string;
  copyleaksEmail: string;
}

export interface CheckRequestOptions {
  includeChatGPT: boolean;
  includeCopyleaks: boolean;
  includeInternet: boolean;
  sensitivity: 'low' | 'medium' | 'high';
}

export interface CheckRequest {
  text: string;
  options: CheckRequestOptions;
}

export interface SourceMatch {
  id: string;
  url: string;
  title: string;
  similarityPercentage: number;
  matchedText: string;
  source: 'copyleaks' | 'chatgpt' | 'web';
}

export interface PlagiarismResult {
  id: string;
  originalText: string;
  similarityScore: number;
  sources: SourceMatch[];
  summary: string;
  timestamp: Date;
  wordCount: number;
  processingTime: number;
  status: 'pending' | 'completed' | 'error';
}
