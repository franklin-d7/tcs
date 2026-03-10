import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Account } from '../domain/Account';
import { AccountRepository } from '../domain/AccountRepository';

@Injectable()
export class GetAllAccounts {
    constructor(private readonly repository: AccountRepository) { }

    execute(): Observable<Account[]> {
        return this.repository.getAll();
    }
}
