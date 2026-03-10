import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Transaction } from '../domain/Transaction';
import { TransactionRepository } from '../domain/TransactionRepository';

@Injectable()
export class GetAllTransactions {
  constructor(private readonly repository: TransactionRepository) {}

  execute(): Observable<Transaction[]> {
    return this.repository.getAll();
  }
}
