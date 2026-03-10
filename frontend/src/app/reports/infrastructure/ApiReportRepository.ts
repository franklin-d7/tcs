import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { ReportResponse, ReportEntry } from '../domain/Report';
import { ReportRepository } from '../domain/ReportRepository';
import { environment } from '../../../environments/environment';

@Injectable()
export class ApiReportRepository extends ReportRepository {
  constructor(private readonly http: HttpClient) {
    super();
  }

  generate(clientId: string, startDate: string, endDate: string): Observable<ReportResponse> {
    const start = startDate.includes('T') ? startDate : `${startDate}T00:00:00`;
    const end = endDate.includes('T') ? endDate : `${endDate}T23:59:59`;
    const url = `${environment.apiUrl}/api/reportes?clienteId=${clientId}&fechaInicio=${start}&fechaFin=${end}`;
    return this.http.get<any>(url).pipe(
      map((response) => this.mapToReportResponse(response))
    );
  }

  private mapToReportResponse(raw: any): ReportResponse {
    const entries: ReportEntry[] = (raw.data || []).map((item: any) => ({
      date: item['Fecha'] ?? '',
      accountNumber: item['Numero Cuenta'] ?? '',
      type: item['Tipo'] ?? '',
      initialBalance: item['Saldo Inicial'] ?? 0,
      transaction: item['Movimiento'] ?? 0,
      availableBalance: item['Saldo Disponible'] ?? 0,
    }));
    return { entries, pdfBase64: raw.pdfBase64 ?? '' };
  }
}
