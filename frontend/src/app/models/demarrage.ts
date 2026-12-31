export interface Demarrage {
  id: number;
  pompeId: number;
  reservoirId: number;
  statut: 'ACCEPTEE' | 'REFUSEE';
  raison: string;
  dateDecision: string;
}
