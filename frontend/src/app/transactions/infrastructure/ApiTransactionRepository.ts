import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Transaction } from '../domain/Transaction';
import { TransactionRepository } from '../domain/TransactionRepository';
import { environment } from '../../../environments/environment';

@Injectable()
export class ApiTransactionRepository extends TransactionRepository {
  private readonly apiUrl = `${environment.apiUrl}/api/movimientos`;

  constructor(private readonly http: HttpClient) {
    super();
  }

  private toTransaction(raw: any): Transaction {
    return {
      id: raw.id ?? '',
      date: raw.fecha ?? raw.date ?? '',
      transactionType: raw.tipoMovimiento ?? raw.transactionType ?? '',
      amount: raw.valor ?? raw.amount ?? 0,
      balance: raw.saldo ?? raw.balance ?? 0,
      accountNumber: raw.numeroCuenta ?? raw.accountNumber ?? '',
    };
  }

  getAll(): Observable<Transaction[]> {
    return this.http
      .get<any[]>(this.apiUrl)
      .pipe(map((data) => data.map((r) => this.toTransaction(r))));
  }

  save(data: { accountNumber: string; amount: number }): Observable<Transaction> {
    return this.http.post<Transaction>(this.apiUrl, {
      numeroCuenta: data.accountNumber,
      valor: String(data.amount),
    });
  }
}
