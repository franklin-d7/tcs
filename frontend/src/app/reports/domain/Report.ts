export interface ReportEntry {
  date: string;
  accountNumber: string;
  type: string;
  initialBalance: number;
  transaction: number;
  availableBalance: number;
}

export interface ReportResponse {
  entries: ReportEntry[];
  pdfBase64: string;
}
