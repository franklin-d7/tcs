import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Client } from '../domain/Client';
import { ClientRepository } from '../domain/ClientRepository';

@Injectable()
export class GetAllClients {
    constructor(private readonly repository: ClientRepository) { }

    execute(): Observable<Client[]> {
        return this.repository.getAll();
    }
}
