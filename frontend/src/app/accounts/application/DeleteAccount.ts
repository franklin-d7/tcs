import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { AccountRepository } from '../domain/AccountRepository';

@Injectable()
export class DeleteAccount {
  constructor(private readonly repository: AccountRepository) {}

  execute(id: string): Observable<void> {
    return this.repository.delete(id);
  }
}
