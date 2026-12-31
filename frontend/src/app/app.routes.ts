import { Routes } from '@angular/router';
import { Alertes } from './pages/alertes/alertes';
import { Consommations } from './pages/consommations/consommations';
import { Debits } from './pages/debits/debits';
import { Demarrages } from './pages/demarrages/demarrages';
import { Pompes } from './pages/pompes/pompes';
import { Reservoirs } from './pages/reservoirs/reservoirs';

export const routes: Routes = [
  { path: '', redirectTo: 'pompes', pathMatch: 'full' },
  { path: 'pompes', component: Pompes },
  { path: 'reservoirs', component: Reservoirs },
  { path: 'demarrages', component: Demarrages },
  { path: 'consommations', component: Consommations },
  { path: 'debits', component: Debits },
  { path: 'alertes', component: Alertes },
  { path: '**', redirectTo: 'pompes' },
];
