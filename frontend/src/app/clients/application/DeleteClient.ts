import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ClientRepository } from '../domain/ClientRepository';

@Injectable()
export class DeleteClient {
    constructor(private readonly repository: ClientRepository) { }

    execute(id: string): Observable<void> {
        return this.repository.delete(id);
    }
}
