import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Account } from '../domain/Account';
import { AccountRepository } from '../domain/AccountRepository';
import { environment } from '../../../environments/environment';

@Injectable()
export class ApiAccountRepository extends AccountRepository {
  private readonly apiUrl = `${environment.apiUrl}/api/cuentas`;

  constructor(private readonly http: HttpClient) {
    super();
  }

  private toAccount(raw: any): Account {
    return {
      accountNumber: raw.numeroCuenta ?? raw.accountNumber ?? '',
      accountType: raw.tipoCuenta ?? raw.accountType ?? '',
      initialBalance: raw.saldoInicial ?? raw.saldo ?? raw.initialBalance ?? 0,
      active: raw.estado ?? raw.active ?? true,
      clientId: raw.clienteId ?? raw.clientId ?? '',
    };
  }

  private toRequest(account: Account): any {
    return {
      numeroCuenta: account.accountNumber,
      tipoCuenta: account.accountType,
      saldoInicial: account.initialBalance,
      estado: account.active,
      clienteId: account.clientId,
    };
  }

  getAll(): Observable<Account[]> {
    return this.http.get<any[]>(this.apiUrl).pipe(map((data) => data.map((r) => this.toAccount(r))));
  }

  save(account: Account): Observable<Account> {
    return this.http.post<Account>(this.apiUrl, this.toRequest(account));
  }

  update(id: string, account: Account): Observable<Account> {
    return this.http.put<Account>(`${this.apiUrl}/${id}`, this.toRequest(account));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
