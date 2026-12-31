import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Pompe } from '../models/pompe';

@Injectable({ providedIn: 'root' })
export class PompeService {
  private http = inject(HttpClient);
  private url = `${API_URL}/pompes`;

  consulter() {
    return this.http.get<Pompe[]>(this.url);
  }

  consulterParId(id: number) {
    return this.http.get<Pompe>(`${this.url}/${id}`);
  }

  ajouter(pompe: Omit<Pompe, 'id'>) {
    return this.http.post(this.url, pompe, { responseType: 'text' });
  }

  update(id: number, pompe: Omit<Pompe, 'id'>) {
    return this.http.put(`${this.url}/${id}`, pompe, { responseType: 'text' });
  }

  supprimer(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }
}
