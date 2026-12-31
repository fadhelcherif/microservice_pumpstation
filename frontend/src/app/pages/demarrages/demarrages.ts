import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Demarrage } from '../../models/demarrage';
import { Pompe } from '../../models/pompe';
import { Reservoir } from '../../models/reservoir';
import { DemarrageService } from '../../services/demarrage.service';
import { PompeService } from '../../services/pompe.service';
import { ReservoirService } from '../../services/reservoir.service';

@Component({
  selector: 'app-demarrages',
  imports: [FormsModule, DatePipe],
  templateUrl: './demarrages.html',
})
export class Demarrages {
  private demarrageService = inject(DemarrageService);
  private pompeService = inject(PompeService);
  private reservoirService = inject(ReservoirService);

  demarrages = signal<Demarrage[]>([]);
  pompes = signal<Pompe[]>([]);
  reservoirs = signal<Reservoir[]>([]);
  pompeId = signal<number | null>(null);
  reservoirId = signal<number | null>(null);
  decision = signal<Demarrage | null>(null);
  erreur = signal('');

  constructor() {
    this.pompeService.consulter().subscribe({
      next: (liste) => this.pompes.set(liste),
      error: () => this.erreur.set('Impossible de charger les pompes.'),
    });
    this.reservoirService.consulter().subscribe({
      next: (liste) => this.reservoirs.set(liste),
      error: () => this.erreur.set('Impossible de charger les réservoirs.'),
    });
    this.consulter();
  }

  consulter() {
    this.demarrageService.consulter().subscribe({
      next: (liste) => this.demarrages.set(liste),
      error: () => this.erreur.set("Impossible de charger l'historique des démarrages."),
    });
  }

  ajouter() {
    this.erreur.set('');
    this.decision.set(null);
    this.demarrageService.ajouter(this.pompeId()!, this.reservoirId()!).subscribe({
      next: (reponse) => {
        this.decision.set(reponse);
        this.consulter();
      },
      error: () => this.erreur.set('Impossible de demander le démarrage.'),
    });
  }

  nomPompe(id: number) {
    return this.pompes().find((p) => p.id === id)?.nom ?? id;
  }

  nomReservoir(id: number) {
    return this.reservoirs().find((r) => r.id === id)?.nom ?? id;
  }
}
