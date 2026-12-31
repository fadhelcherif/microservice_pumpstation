import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Reservoir } from '../models/reservoir';

@Injectable({ providedIn: 'root' })
export class ReservoirService {
  private http = inject(HttpClient);
  private url = `${API_URL}/reservoirs`;

  consulter() {
    return this.http.get<Reservoir[]>(this.url);
  }

  ajouter(reservoir: Omit<Reservoir, 'id'>) {
    return this.http.post(this.url, reservoir, { responseType: 'text' });
  }

  update(id: number, reservoir: Omit<Reservoir, 'id'>) {
    return this.http.put(`${this.url}/${id}`, reservoir, { responseType: 'text' });
  }

  supprimer(id: number) {
    return this.http.delete(`${this.url}/${id}`, { responseType: 'text' });
  }
}
