import { HttpErrorResponse } from '@angular/common/http';
import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Reservoir } from '../../models/reservoir';
import { ReservoirService } from '../../services/reservoir.service';

@Component({
  selector: 'app-reservoirs',
  imports: [FormsModule],
  templateUrl: './reservoirs.html',
})
export class Reservoirs {
  private reservoirService = inject(ReservoirService);

  reservoirs = signal<Reservoir[]>([]);
  nom = signal('');
  capaciteTotale = signal<number | null>(null);
  volumeActuel = signal<number | null>(null);
  localisation = signal('');
  idModifie = signal<number | null>(null); // null = mode ajout
  message = signal('');
  erreur = signal('');

  constructor() {
    this.consulter();
  }

  consulter() {
    this.reservoirService.consulter().subscribe({
      next: (liste) => this.reservoirs.set(liste),
      error: () => this.erreur.set('Impossible de charger les réservoirs.'),
    });
  }

  enregistrer() {
    this.effacerMessages();
    const corps = {
      nom: this.nom(),
      capaciteTotale: this.capaciteTotale()!,
      volumeActuel: this.volumeActuel()!,
      localisation: this.localisation(),
    };
    const id = this.idModifie();
    const requete =
      id === null ? this.reservoirService.ajouter(corps) : this.reservoirService.update(id, corps);

    requete.subscribe({
      next: (texte) => {
        this.message.set(texte);
        this.annuler();
        this.consulter();
      },
      error: (e: HttpErrorResponse) => {
        if (e.status === 400) {
          this.erreur.set('Refusé : le volume actuel dépasse la capacité totale.');
        } else {
          this.erreur.set("Impossible d'enregistrer le réservoir.");
        }
      },
    });
  }

  supprimer(reservoir: Reservoir) {
    if (!confirm(`Supprimer le réservoir « ${reservoir.nom} » ?`)) {
      return;
    }
    this.effacerMessages();
    this.reservoirService.supprimer(reservoir.id).subscribe({
      next: (texte) => {
        if (this.idModifie() === reservoir.id) {
          this.annuler();
        }
        this.message.set(texte);
        this.consulter();
      },
      error: () => this.erreur.set('Impossible de supprimer le réservoir.'),
    });
  }

  modifier(reservoir: Reservoir) {
    this.effacerMessages();
    this.idModifie.set(reservoir.id);
    this.nom.set(reservoir.nom);
    this.capaciteTotale.set(reservoir.capaciteTotale);
    this.volumeActuel.set(reservoir.volumeActuel);
    this.localisation.set(reservoir.localisation);
  }

  annuler() {
    this.idModifie.set(null);
    this.nom.set('');
    this.capaciteTotale.set(null);
    this.volumeActuel.set(null);
    this.localisation.set('');
  }

  niveau(reservoir: Reservoir) {
    if (!reservoir.capaciteTotale) {
      return 0;
    }
    return Math.round((reservoir.volumeActuel / reservoir.capaciteTotale) * 100);
  }

  private effacerMessages() {
    this.message.set('');
    this.erreur.set('');
  }
}
