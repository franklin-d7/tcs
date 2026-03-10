import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Client } from '../domain/Client';
import { ClientRepository } from '../domain/ClientRepository';

@Injectable()
export class CreateClient {
    constructor(private readonly repository: ClientRepository) { }

    execute(client: Client): Observable<Client> {
        return this.repository.save(client);
    }
}
