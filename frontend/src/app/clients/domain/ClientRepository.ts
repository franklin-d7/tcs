import { Observable } from 'rxjs';
import { Client } from './Client';

export abstract class ClientRepository {
    abstract getAll(): Observable<Client[]>;
    abstract getById(id: string): Observable<Client>;
    abstract save(client: Client): Observable<Client>;
    abstract update(id: string, client: Client): Observable<Client>;
    abstract delete(id: string): Observable<void>;
}
