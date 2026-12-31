import { HttpClient } from '@angular/common/http';
import { Injectable, inject } from '@angular/core';
import { API_URL } from '../config';
import { Demarrage } from '../models/demarrage';

@Injectable({ providedIn: 'root' })
export class DemarrageService {
  private http = inject(HttpClient);
  private url = `${API_URL}/demarrages`;

  consulter() {
    return this.http.get<Demarrage[]>(this.url);
  }

  // Seule requête POST qui retourne du JSON et non du texte
  ajouter(pompeId: number, reservoirId: number) {
    return this.http.post<Demarrage>(this.url, { pompeId, reservoirId });
  }
}
