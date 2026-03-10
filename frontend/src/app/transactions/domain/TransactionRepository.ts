import { Observable } from 'rxjs';
import { Transaction } from './Transaction';

export abstract class TransactionRepository {
  abstract getAll(): Observable<Transaction[]>;
  abstract save(transaction: { accountNumber: string; amount: number }): Observable<Transaction>;
}
