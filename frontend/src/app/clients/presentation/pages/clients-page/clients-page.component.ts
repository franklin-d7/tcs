import { Component, OnInit, signal, computed } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { GetAllClients } from '../../../application/GetAllClients';
import { CreateClient } from '../../../application/CreateClient';
import { UpdateClient } from '../../../application/UpdateClient';
import { DeleteClient } from '../../../application/DeleteClient';
import { Client } from '../../../domain/Client';
import {
  validateClientName,
  validateClientGender,
  validateClientAge,
  validateClientPhone,
  validateClientAddress,
  validateClientPassword,
} from '../../../domain/ClientValidators';

@Component({
  selector: 'app-clients-page',
  standalone: true,
  imports: [FormsModule],
  templateUrl: './clients-page.component.html',
  styleUrls: ['./clients-page.component.css'],
})
export class ClientsPageComponent implements OnInit {
  // ── List state ──────────────────────────────────────────────────────────
  clients = signal<Client[]>([]);
  searchTerm = signal('');
  filteredClients = computed(() => {
    const term = this.searchTerm().toLowerCase();
    if (!term) return this.clients();
    return this.clients().filter((c) => c.name.toLowerCase().includes(term));
  });

  // ── Form state ───────────────────────────────────────────────────────────
  showForm = signal(false);
  isEditing = signal(false);
  editingId = signal('');

  // Field signals
  nameField = signal('');
  genderField = signal('');
  ageField = signal<number | null>(null);
  addressField = signal('');
  phoneField = signal('');
  passwordField = signal('');
  activeField = signal(true);

  // Error signals — computed from domain validators (null = valid)
  nameError = computed(() => validateClientName(this.nameField()));
  genderError = computed(() => validateClientGender(this.genderField()));
  ageError = computed(() => validateClientAge(this.ageField()));
  addressError = computed(() => validateClientAddress(this.addressField()));
  phoneError = computed(() => validateClientPhone(this.phoneField()));
  passwordError = computed(() => validateClientPassword(this.passwordField()));

  formValid = computed(
    () =>
      !this.nameError() &&
      !this.genderError() &&
      !this.ageError() &&
      !this.addressError() &&
      !this.phoneError() &&
      !this.passwordError(),
  );

  constructor(
    private readonly getAllClients: GetAllClients,
    private readonly createClient: CreateClient,
    private readonly updateClient: UpdateClient,
    private readonly deleteClient: DeleteClient,
  ) { }

  ngOnInit(): void {
    this.loadClients();
  }

  loadClients(): void {
    this.getAllClients.execute().subscribe((data) => this.clients.set(data));
  }

  openCreateForm(): void {
    this.nameField.set('');
    this.genderField.set('');
    this.ageField.set(null);
    this.addressField.set('');
    this.phoneField.set('');
    this.passwordField.set('');
    this.activeField.set(true);
    this.editingId.set('');
    this.isEditing.set(false);
    this.showForm.set(true);
  }

  edit(client: Client): void {
    this.nameField.set(client.name);
    this.genderField.set(client.gender);
    this.ageField.set(client.age);
    this.addressField.set(client.address);
    this.phoneField.set(client.phone);
    this.passwordField.set(client.password);
    this.activeField.set(client.active);
    this.editingId.set(client.clientId);
    this.isEditing.set(true);
    this.showForm.set(true);
  }

  /** Strip digits — name and gender must contain only letters */
  onNameChange(value: string): void {
    this.nameField.set(value.replace(/\d/g, ''));
  }

  onGenderChange(value: string): void {
    this.genderField.set(value.replace(/[^a-zA-ZáéíóúÁÉÍÓÚüÜñÑ\s]/g, ''));
  }

  /** Strip non-digits — phone must contain only numbers */
  onPhoneChange(value: string): void {
    this.phoneField.set(value.replace(/\D/g, ''));
  }

  save(): void {
    if (!this.formValid()) return;

    const clientData: Client = {
      clientId: this.editingId(),
      name: this.nameField(),
      gender: this.genderField(),
      age: this.ageField()!,
      address: this.addressField(),
      phone: this.phoneField(),
      password: this.passwordField(),
      active: this.activeField(),
    };

    if (this.isEditing() && this.editingId()) {
      this.updateClient.execute(this.editingId(), clientData).subscribe(() => this.resetForm());
    } else {
      this.createClient.execute(clientData).subscribe(() => this.resetForm());
    }
  }

  remove(id: string): void {
    if (confirm('Are you sure you want to delete this client?')) {
      this.deleteClient.execute(id).subscribe(() => this.loadClients());
    }
  }

  resetForm(): void {
    this.showForm.set(false);
    this.loadClients();
  }
}
