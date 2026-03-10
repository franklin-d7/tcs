import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Account } from '../domain/Account';
import { AccountRepository } from '../domain/AccountRepository';

@Injectable()
export class UpdateAccount {
    constructor(private readonly repository: AccountRepository) { }

    execute(id: string, account: Account): Observable<Account> {
        return this.repository.update(id, account);
    }
}
