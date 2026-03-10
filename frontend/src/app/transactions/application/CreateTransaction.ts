import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Transaction } from '../domain/Transaction';
import { TransactionRepository } from '../domain/TransactionRepository';

@Injectable()
export class CreateTransaction {
  constructor(private readonly repository: TransactionRepository) {}

  execute(data: { accountNumber: string; amount: number }): Observable<Transaction> {
    return this.repository.save(data);
  }
}
