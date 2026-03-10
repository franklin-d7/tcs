import { Observable } from 'rxjs';

export interface Repository<T, ID> {
    getAll(): Observable<T[]>;
    getById(id: ID): Observable<T>;
    save(entity: T): Observable<T>;
    update(id: ID, entity: T): Observable<T>;
    delete(id: ID): Observable<void>;
}
