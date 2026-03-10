import { Observable } from 'rxjs';
import { Account } from './Account';

export abstract class AccountRepository {
    abstract getAll(): Observable<Account[]>;
    abstract save(account: Account): Observable<Account>;
    abstract update(id: string, account: Account): Observable<Account>;
    abstract delete(id: string): Observable<void>;
}
