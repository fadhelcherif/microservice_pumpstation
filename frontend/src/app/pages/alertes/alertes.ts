import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { Alerte } from '../../models/alerte';
import { Pompe } from '../../models/pompe';
import { AlerteService } from '../../services/alerte.service';
import { PompeService } from '../../services/pompe.service';

@Component({
  selector: 'app-alertes',
  imports: [DatePipe],
  templateUrl: './alertes.html',
})
export class Alertes {
  private alerteService = inject(AlerteService);
  private pompeService = inject(PompeService);

  alertes = signal<Alerte[]>([]);
  pompes = signal<Pompe[]>([]);
  erreur = signal('');

  constructor() {
    this.consulter();
  }

  consulter() {
    this.erreur.set('');
    this.pompeService.consulter().subscribe({
      next: (liste) => this.pompes.set(liste),
      error: () => this.erreur.set('Impossible de charger les pompes.'),
    });
    this.alerteService.consulter().subscribe({
      next: (liste) => this.alertes.set(liste),
      error: () => this.erreur.set('Impossible de charger les alertes.'),
    });
  }

  nomPompe(id: number) {
    return this.pompes().find((p) => p.id === id)?.nom ?? id;
  }
}
