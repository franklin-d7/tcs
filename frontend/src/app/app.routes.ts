import { Routes } from '@angular/router';

export const routes: Routes = [
  { path: '', redirectTo: '/clients', pathMatch: 'full' },
  {
    path: 'clients',
    loadComponent: () =>
      import('./clients/presentation/pages/clients-page/clients-page.component').then(
        (m) => m.ClientsPageComponent
      ),
  },
  {
    path: 'accounts',
    loadComponent: () =>
      import('./accounts/presentation/pages/accounts-page/accounts-page.component').then(
        (m) => m.AccountsPageComponent
      ),
  },
  {
    path: 'transactions',
    loadComponent: () =>
      import('./transactions/presentation/pages/transactions-page/transactions-page.component').then(
        (m) => m.TransactionsPageComponent
      ),
  },
  {
    path: 'reports',
    loadComponent: () =>
      import('./reports/presentation/pages/reports-page/reports-page.component').then(
        (m) => m.ReportsPageComponent
      ),
  },
];
