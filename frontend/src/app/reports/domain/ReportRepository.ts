import { Observable } from 'rxjs';
import { ReportResponse } from './Report';

export abstract class ReportRepository {
  abstract generate(clientId: string, startDate: string, endDate: string): Observable<ReportResponse>;
}
