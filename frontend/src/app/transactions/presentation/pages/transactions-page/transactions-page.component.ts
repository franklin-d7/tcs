import { Component, OnInit, signal, computed } from '@angular/core';
import { DatePipe } from '@angular/common';
import { FormsModule } from '@angular/forms';
import { GetAllTransactions } from '../../../application/GetAllTransactions';
import { CreateTransaction } from '../../../application/CreateTransaction';
import { GetAllAccounts } from '../../../../accounts/application/GetAllAccounts';
import { Transaction } from '../../../domain/Transaction';
import { Account } from '../../../../accounts/domain/Account';
import {
  validateTransactionAmount,
  validateTransactionAccount,
} from '../../../domain/TransactionValidators';

@Component({
  selector: 'app-transactions-page',
  standalone: true,
  imports: [FormsModule, DatePipe],
  templateUrl: './transactions-page.component.html',
  styleUrls: ['./transactions-page.component.css'],
})
export class TransactionsPageComponent implements OnInit {
  transactions = signal<Transaction[]>([]);
  accounts = signal<Account[]>([]);
  showForm = signal(false);
  errorMessage = signal('');

  // Field signals
  accountNumberField = signal('');
  amountField = signal<number | null>(null);

  // Error signals — computed from domain validators (null = valid)
  accountNumberError = computed(() => validateTransactionAccount(this.accountNumberField()));
  amountError = computed(() => validateTransactionAmount(this.amountField()));

  formValid = computed(() => !this.accountNumberError() && !this.amountError());

  constructor(
    private readonly getAllTransactions: GetAllTransactions,
    private readonly createTransaction: CreateTransaction,
    private readonly getAllAccounts: GetAllAccounts,
  ) { }

  ngOnInit(): void {
    this.loadData();
  }

  loadData(): void {
    this.getAllTransactions.execute().subscribe((data) => this.transactions.set(data));
    this.getAllAccounts.execute().subscribe((data) => this.accounts.set(data));
  }

  save(): void {
    if (!this.formValid()) return;

    this.errorMessage.set('');
    this.createTransaction
      .execute({ accountNumber: this.accountNumberField(), amount: this.amountField()! })
      .subscribe({
        next: () => {
          this.showForm.set(false);
          this.accountNumberField.set('');
          this.amountField.set(null);
          this.loadData();
        },
        error: (err) => {
          this.errorMessage.set(err.error?.error || 'Error processing transaction');
        },
      });
  }

  openForm(): void {
    this.showForm.set(true);
    this.accountNumberField.set('');
    this.amountField.set(null);
    this.errorMessage.set('');
  }
}
