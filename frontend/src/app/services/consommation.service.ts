import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Consommation } from '../models/consommation';

@Injectable({ providedIn: 'root' })
export class ConsommationService {
  private http = inject(HttpClient);
  private url = `${API_URL}/consommations`;

  consulter() {
    return this.http.get<Consommation[]>(this.url);
  }

  ajouter(puissanceMesuree: number, pompeId: number) {
    const corps = { puissanceMesuree, pompe: { id: pompeId } };
    return this.http.post(this.url, corps, { responseType: 'text' });
  }
}
