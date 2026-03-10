import { Component, OnInit, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { GenerateReport } from '../../../application/GenerateReport';
import { GetAllClients } from '../../../../clients/application/GetAllClients';
import { Client } from '../../../../clients/domain/Client';
import { ReportEntry } from '../../../domain/Report';

@Component({
  selector: 'app-reports-page',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './reports-page.component.html',
  styleUrls: ['./reports-page.component.css']
})
export class ReportsPageComponent implements OnInit {
  clients = signal<Client[]>([]);
  reportEntries = signal<ReportEntry[]>([]);
  pdfBase64 = signal('');
  filter = { clientId: '', startDate: '', endDate: '' };

  constructor(
    private readonly generateReport: GenerateReport,
    private readonly getAllClients: GetAllClients
  ) { }

  ngOnInit(): void {
    this.getAllClients.execute().subscribe((data) => this.clients.set(data));
  }

  generate(): void {
    if (!this.filter.clientId || !this.filter.startDate || !this.filter.endDate) return;
    this.generateReport
      .execute(this.filter.clientId, this.filter.startDate, this.filter.endDate)
      .subscribe((response) => {
        this.reportEntries.set(response.entries);
        this.pdfBase64.set(response.pdfBase64);
      });
  }

  downloadPdf(): void {
    if (!this.pdfBase64()) return;
    const link = document.createElement('a');
    link.href = `data:application/pdf;base64,${this.pdfBase64()}`;
    link.download = 'AccountStatement.pdf';
    link.click();
  }
}
