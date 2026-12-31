export interface Pompe {
  id: number;
  nom: string;
  puissance: number;
  statut: 'EN_MARCHE' | 'ARRETEE';
}
