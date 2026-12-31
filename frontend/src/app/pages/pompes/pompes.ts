import { Component, inject, signal } from '@angular/core';
import { FormsModule } from '@angular/forms';
import { Pompe } from '../../models/pompe';
import { PompeService } from '../../services/pompe.service';

@Component({
  selector: 'app-pompes',
  imports: [FormsModule],
  templateUrl: './pompes.html',
})
export class Pompes {
  private pompeService = inject(PompeService);

  pompes = signal<Pompe[]>([]);
  nom = signal('');
  puissance = signal<number | null>(null);
  idModifie = signal<number | null>(null); // null = mode ajout
  message = signal('');
  erreur = signal('');

  constructor() {
    this.consulter();
  }

  consulter() {
    this.pompeService.consulter().subscribe({
      next: (liste) => this.pompes.set(liste),
      error: () => this.erreur.set('Impossible de charger les pompes.'),
    });
  }

  enregistrer() {
    this.effacerMessages();
    const nom = this.nom();
    const puissance = this.puissance()!;
    const id = this.idModifie();

    if (id === null) {
      this.pompeService.ajouter({ nom, puissance, statut: 'ARRETEE' }).subscribe({
        next: (texte) => this.reussir(texte),
        error: () => this.erreur.set("Impossible d'ajouter la pompe."),
      });
    } else {
      this.update(id, nom, puissance);
    }
  }

  update(id: number, nom: string, puissance: number) {
    // On relit la pompe pour garder son statut actuel
    this.pompeService.consulterParId(id).subscribe({
      next: (pompe) => {
        this.pompeService.update(id, { nom, puissance, statut: pompe.statut }).subscribe({
          next: (texte) => this.reussir(texte),
          error: () => this.erreur.set('Impossible de modifier la pompe.'),
        });
      },
      error: () => this.erreur.set('Impossible de modifier la pompe.'),
    });
  }

  arreter(pompe: Pompe) {
    this.effacerMessages();
    const corps = { nom: pompe.nom, puissance: pompe.puissance, statut: 'ARRETEE' as const };
    this.pompeService.update(pompe.id, corps).subscribe({
      next: () => {
        this.message.set('Pompe arrêtée');
        this.consulter();
      },
      error: () => this.erreur.set("Impossible d'arrêter la pompe."),
    });
  }

  supprimer(pompe: Pompe) {
    if (!confirm(`Supprimer la pompe « ${pompe.nom} » ?`)) {
      return;
    }
    this.effacerMessages();
    this.pompeService.supprimer(pompe.id).subscribe({
      next: (texte) => {
        if (this.idModifie() === pompe.id) {
          this.annuler();
        }
        this.message.set(texte);
        this.consulter();
      },
      error: () =>
        this.erreur.set(
          'Impossible de supprimer la pompe. Elle a peut-être déjà des consommations enregistrées.',
        ),
    });
  }

  modifier(pompe: Pompe) {
    this.effacerMessages();
    this.idModifie.set(pompe.id);
    this.nom.set(pompe.nom);
    this.puissance.set(pompe.puissance);
  }

  annuler() {
    this.idModifie.set(null);
    this.nom.set('');
    this.puissance.set(null);
  }

  private reussir(texte: string) {
    this.message.set(texte);
    this.annuler();
    this.consulter();
  }

  private effacerMessages() {
    this.message.set('');
    this.erreur.set('');
  }
}
