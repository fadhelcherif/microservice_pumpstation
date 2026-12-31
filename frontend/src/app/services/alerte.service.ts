import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Alerte } from '../models/alerte';

@Injectable({ providedIn: 'root' })
export class AlerteService {
  private http = inject(HttpClient);

  consulter() {
    return this.http.get<Alerte[]>(`${API_URL}/alertes`);
  }
}
