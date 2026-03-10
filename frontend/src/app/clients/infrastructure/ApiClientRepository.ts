import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable, map } from 'rxjs';
import { Client } from '../domain/Client';
import { ClientRepository } from '../domain/ClientRepository';
import { environment } from '../../../environments/environment';

@Injectable()
export class ApiClientRepository extends ClientRepository {
  private readonly apiUrl = `${environment.apiUrl}/api/clientes`;

  constructor(private readonly http: HttpClient) {
    super();
  }

  private toClient(raw: any): Client {
    return {
      clientId: raw.id ?? raw.clientId ?? '',
      name: raw.nombre ?? raw.name ?? '',
      gender: raw.genero ?? raw.gender ?? '',
      age: raw.edad ?? raw.age ?? 0,
      address: raw.direccion ?? raw.address ?? '',
      phone: raw.telefono ?? raw.phone ?? '',
      password: raw.contrasena ?? raw.password ?? '',
      active: raw.estado ?? raw.active ?? true,
    };
  }

  private toRequest(client: Client): any {
    return {
      nombre: client.name,
      genero: client.gender,
      edad: client.age,
      direccion: client.address,
      telefono: client.phone,
      contrasena: client.password,
      estado: client.active,
    };
  }

  getAll(): Observable<Client[]> {
    return this.http.get<any[]>(this.apiUrl).pipe(map((data) => data.map((r) => this.toClient(r))));
  }

  getById(id: string): Observable<Client> {
    return this.http.get<any>(`${this.apiUrl}/${id}`).pipe(map((r) => this.toClient(r)));
  }

  save(client: Client): Observable<Client> {
    const id = client.clientId?.trim() || crypto.randomUUID();
    return this.http.post<Client>(this.apiUrl, { id, ...this.toRequest(client) });
  }

  update(id: string, client: Client): Observable<Client> {
    return this.http.put<Client>(`${this.apiUrl}/${id}`, this.toRequest(client));
  }

  delete(id: string): Observable<void> {
    return this.http.delete<void>(`${this.apiUrl}/${id}`);
  }
}
