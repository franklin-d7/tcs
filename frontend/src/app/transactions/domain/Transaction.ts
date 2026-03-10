export interface Transaction {
  id?: string;
  date: string;
  transactionType: string;
  amount: number;
  balance: number;
  accountNumber: string;
}
