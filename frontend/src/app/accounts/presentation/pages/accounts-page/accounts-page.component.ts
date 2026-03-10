import { Component, OnInit, signal, computed } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { GetAllAccounts } from '../../../application/GetAllAccounts';
import { CreateAccount } from '../../../application/CreateAccount';
import { UpdateAccount } from '../../../application/UpdateAccount';
import { DeleteAccount } from '../../../application/DeleteAccount';
import { GetAllClients } from '../../../../clients/application/GetAllClients';
import { Account } from '../../../domain/Account';
import { Client } from '../../../../clients/domain/Client';
import {
  validateAccountNumber,
  validateInitialBalance,
  validateAccountClient,
} from '../../../domain/AccountValidators';

@Component({
  selector: 'app-accounts-page',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './accounts-page.component.html',
  styleUrls: ['./accounts-page.component.css'],
})
export class AccountsPageComponent implements OnInit {
  // ── List state ──────────────────────────────────────────────────────────
  accounts = signal<Account[]>([]);
  clients = signal<Client[]>([]);
  searchTerm = signal('');
  filteredAccounts = computed(() => {
    const term = this.searchTerm();
    if (!term) return this.accounts();
    return this.accounts().filter((a) => a.accountNumber.includes(term));
  });

  // ── Form state ───────────────────────────────────────────────────────────
  showForm = signal(false);
  isEditing = signal(false);

  // Field signals
  accountNumberField = signal('');
  accountTypeField = signal('Ahorros');
  initialBalanceField = signal<number | null>(null);
  clientIdField = signal('');
  activeField = signal(true);

  // Error signals — computed from domain validators (null = valid)
  accountNumberError = computed(() => validateAccountNumber(this.accountNumberField()));
  initialBalanceError = computed(() => validateInitialBalance(this.initialBalanceField()));
  clientIdError = computed(() => validateAccountClient(this.clientIdField()));

  formValid = computed(
    () => !this.accountNumberError() && !this.initialBalanceError() && !this.clientIdError(),
  );

  constructor(
    private readonly getAllAccounts: GetAllAccounts,
    private readonly createAccount: CreateAccount,
    private readonly updateAccount: UpdateAccount,
    private readonly deleteAccount: DeleteAccount,
    private readonly getAllClients: GetAllClients,
  ) { }

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.getAllAccounts.execute().subscribe((data) => this.accounts.set(data));
    this.getAllClients.execute().subscribe((data) => this.clients.set(data));
  }

  openCreateForm(): void {
    this.accountNumberField.set('');
    this.accountTypeField.set('Ahorros');
    this.initialBalanceField.set(null);
    this.clientIdField.set('');
    this.activeField.set(true);
    this.isEditing.set(false);
    this.showForm.set(true);
  }

  edit(account: Account): void {
    this.accountNumberField.set(account.accountNumber);
    this.accountTypeField.set(account.accountType);
    this.initialBalanceField.set(account.initialBalance);
    this.clientIdField.set(account.clientId);
    this.activeField.set(account.active);
    this.isEditing.set(true);
    this.showForm.set(true);
  }

  /** Strip non-alphanumeric characters — account number must be alphanumeric */
  onAccountNumberChange(value: string): void {
    this.accountNumberField.set(value.replace(/[^a-zA-Z0-9]/g, ''));
  }

  save(): void {
    if (!this.formValid()) return;

    const accountData: Account = {
      accountNumber: this.accountNumberField(),
      accountType: this.accountTypeField(),
      initialBalance: this.initialBalanceField()!,
      active: this.activeField(),
      clientId: this.clientIdField(),
    };

    if (this.isEditing()) {
      this.updateAccount
        .execute(this.accountNumberField(), accountData)
        .subscribe(() => this.resetForm());
    } else {
      this.createAccount.execute(accountData).subscribe(() => this.resetForm());
    }
  }

  remove(id: string): void {
    if (confirm('Are you sure you want to delete this account?')) {
      this.deleteAccount.execute(id).subscribe(() => this.loadData());
    }
  }

  resetForm(): void {
    this.showForm.set(false);
    this.loadData();
  }
}
