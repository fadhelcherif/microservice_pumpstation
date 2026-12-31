import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Debit } from '../models/debit';

@Injectable({ providedIn: 'root' })
export class DebitService {
  private http = inject(HttpClient);
  private url = `${API_URL}/debits`;

  consulter() {
    return this.http.get<Debit[]>(this.url);
  }

  consulterParPompe(pompeId: number) {
    return this.http.get<Debit[]>(`${this.url}/pompe/${pompeId}`);
  }

  ajouter(pompeId: number, debit: number, unite: string) {
    return this.http.post(this.url, { pompeId, debit, unite }, { responseType: 'text' });
  }
}
