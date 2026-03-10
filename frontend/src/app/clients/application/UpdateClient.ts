import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Client } from '../domain/Client';
import { ClientRepository } from '../domain/ClientRepository';

@Injectable()
export class UpdateClient {
    constructor(private readonly repository: ClientRepository) { }

    execute(id: string, client: Client): Observable<Client> {
        return this.repository.update(id, client);
    }
}
