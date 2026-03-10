import { ApplicationConfig, provideZonelessChangeDetection } from '@angular/core';
import { provideRouter } from '@angular/router';
import { provideHttpClient } from '@angular/common/http';
import { routes } from './app.routes';

// --- Clients: Domain Port → Infrastructure Adapter ---
import { ClientRepository } from './clients/domain/ClientRepository';
import { ApiClientRepository } from './clients/infrastructure/ApiClientRepository';
import { GetAllClients } from './clients/application/GetAllClients';
import { CreateClient } from './clients/application/CreateClient';
import { UpdateClient } from './clients/application/UpdateClient';
import { DeleteClient } from './clients/application/DeleteClient';

// --- Accounts: Domain Port → Infrastructure Adapter ---
import { AccountRepository } from './accounts/domain/AccountRepository';
import { ApiAccountRepository } from './accounts/infrastructure/ApiAccountRepository';
import { GetAllAccounts } from './accounts/application/GetAllAccounts';
import { CreateAccount } from './accounts/application/CreateAccount';
import { UpdateAccount } from './accounts/application/UpdateAccount';
import { DeleteAccount } from './accounts/application/DeleteAccount';

// --- Transactions: Domain Port → Infrastructure Adapter ---
import { TransactionRepository } from './transactions/domain/TransactionRepository';
import { ApiTransactionRepository } from './transactions/infrastructure/ApiTransactionRepository';
import { GetAllTransactions } from './transactions/application/GetAllTransactions';
import { CreateTransaction } from './transactions/application/CreateTransaction';

// --- Reports: Domain Port → Infrastructure Adapter ---
import { ReportRepository } from './reports/domain/ReportRepository';
import { ApiReportRepository } from './reports/infrastructure/ApiReportRepository';
import { GenerateReport } from './reports/application/GenerateReport';

export const appConfig: ApplicationConfig = {
  providers: [
    provideRouter(routes),
    provideZonelessChangeDetection(),
    provideHttpClient(),

    // Dependency Inversion: bind abstract ports to concrete adapters
    { provide: ClientRepository, useClass: ApiClientRepository },
    { provide: AccountRepository, useClass: ApiAccountRepository },
    { provide: TransactionRepository, useClass: ApiTransactionRepository },
    { provide: ReportRepository, useClass: ApiReportRepository },

    // Application use cases
    GetAllClients,
    CreateClient,
    UpdateClient,
    DeleteClient,
    GetAllAccounts,
    CreateAccount,
    UpdateAccount,
    DeleteAccount,
    GetAllTransactions,
    CreateTransaction,
    GenerateReport,
  ],
};
