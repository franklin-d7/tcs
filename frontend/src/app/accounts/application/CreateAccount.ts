import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Account } from '../domain/Account';
import { AccountRepository } from '../domain/AccountRepository';

@Injectable()
export class CreateAccount {
    constructor(private readonly repository: AccountRepository) { }

    execute(account: Account): Observable<Account> {
        return this.repository.save(account);
    }
}
