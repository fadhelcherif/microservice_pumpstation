import { DatePipe } from '@angular/common';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Debit } from '../../models/debit';
import { Pompe } from '../../models/pompe';
import { DebitService } from '../../services/debit.service';
import { PompeService } from '../../services/pompe.service';

@Component({
  selector: 'app-debits',
  imports: [FormsModule, DatePipe],
  templateUrl: './debits.html',
})
export class Debits {
  private debitService = inject(DebitService);
  private pompeService = inject(PompeService);

  debits = signal<Debit[]>([]);
  pompes = signal<Pompe[]>([]);
  pompeId = signal<number | null>(null);
  debit = signal<number | null>(null);
  unite = signal('m3/h');
  filtre = signal<number | null>(null); // null = toutes les pompes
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
    const id = this.filtre();
    const requete =
      id === null ? this.debitService.consulter() : this.debitService.consulterParPompe(id);

    requete.subscribe({
      next: (liste) => this.debits.set(liste),
      error: () => {
        this.debits.set([]);
        this.erreur.set('Impossible de charger les débits.');
      },
    });
  }

  filtrer(pompeId: number | null) {
    this.erreur.set('');
    this.filtre.set(pompeId);
    this.consulter();
  }

  ajouter() {
    this.message.set('');
    this.erreur.set('');
    this.debitService.ajouter(this.pompeId()!, this.debit()!, this.unite()).subscribe({
      next: (texte) => {
        this.message.set(texte);
        this.debit.set(null);
        this.consulter();
      },
      error: () => this.erreur.set("Impossible d'ajouter le débit."),
    });
  }

  nomPompe(id: number) {
    return this.pompes().find((p) => p.id === id)?.nom ?? id;
  }
}
