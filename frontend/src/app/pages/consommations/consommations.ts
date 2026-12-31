import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Consommation } from '../../models/consommation';
import { Pompe } from '../../models/pompe';
import { ConsommationService } from '../../services/consommation.service';
import { PompeService } from '../../services/pompe.service';

@Component({
  selector: 'app-consommations',
  imports: [FormsModule, DatePipe],
  templateUrl: './consommations.html',
})
export class Consommations {
  private consommationService = inject(ConsommationService);
  private pompeService = inject(PompeService);

  consommations = signal<Consommation[]>([]);
  pompes = signal<Pompe[]>([]);
  pompeId = signal<number | null>(null);
  puissanceMesuree = signal<number | null>(null);
  message = signal('');
  erreur = signal('');

  constructor() {
    this.pompeService.consulter().subscribe({
      next: (liste) => this.pompes.set(liste),
      error: () => this.erreur.set('Impossible de charger les pompes.'),
    });
    this.consulter();
  }

  consulter() {
    this.consommationService.consulter().subscribe({
      next: (liste) => this.consommations.set(liste),
      error: () => this.erreur.set('Impossible de charger les consommations.'),
    });
  }

  ajouter() {
    this.message.set('');
    this.erreur.set('');
    this.consommationService.ajouter(this.puissanceMesuree()!, this.pompeId()!).subscribe({
      next: (texte) => {
        this.message.set(texte);
        this.puissanceMesuree.set(null);
        this.consulter();
      },
      error: () => this.erreur.set("Impossible d'ajouter la consommation."),
    });
  }

  nomPompe(id: number) {
    return this.pompes().find((p) => p.id === id)?.nom ?? id;
  }
}
