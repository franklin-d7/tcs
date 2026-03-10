import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { ReportResponse } from '../domain/Report';
import { ReportRepository } from '../domain/ReportRepository';

@Injectable()
export class GenerateReport {
  constructor(private readonly repository: ReportRepository) {}

  execute(clientId: string, startDate: string, endDate: string): Observable<ReportResponse> {
    const formattedStart = startDate + 'T00:00:00.000Z';
    const formattedEnd = endDate + 'T23:59:59.000Z';
    return this.repository.generate(clientId, formattedStart, formattedEnd);
  }
}
