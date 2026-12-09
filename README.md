#  SOSIntervention — Application Mobile Android

Application mobile Android développée en **Java** permettant de rechercher, filtrer et contacter rapidement des experts d'intervention d'urgence (plomberie, électricité, serrurerie, etc.).

* **Établissement :** [FSEGT / Campus manar]
* **Matière :** Développement Mobile (Android / Java)
* **Année universitaire :** 2026 – 2027

---

##  Équipe & Répartition des Modules

| Membre (Nom Complet) | Branche Git | Responsabilité |
| :--- | :--- | :--- |
| **Nour Satouri a04** (M1) | `nour` | Liste principale des experts (`MainActivity`), recherche & filtrage, navigation vers le détail |
| **Ghezlene Agrebi a01** (M2) | `ghezlene` | Modèle de données (`Expert.java`), source de données, adaptateur personnalisé (`Adapter`) |
| **Ghofrane Jelassi a01** (M3) | `ghofrane` | Fiche détaillée de l'intervenant (`DetailActivity`), actions rapides (Appel, GPS, Devis) |

---

## Fonctionnalités Principales

### 1. Liste & Filtrage (`MainActivity`)
* Affichage dynamique des intervenants avec spécialité, tarif horaire et statut de disponibilité.
* Recherche et filtrage en temps réel par spécialité ou disponibilité.

### 2. Fiche Détaillée & Actions Implicites (`DetailActivity`)
* **Affichage complet :** Nom, spécialité, rang dans la liste (`n°X sur Y`), tarif formaté (`DT/h`), coordonnées GPS et statut coloré (Vert = Disponible, Rouge = Indisponible).
* **Appeler (`ACTION_DIAL`) :** Ouvre le composeur téléphonique pré-rempli avec le numéro de l'expert.
* **Localiser (`ACTION_VIEW` geo) :** Ouvre Google Maps directement sur la position GPS de l'intervenant.
* **Demander un devis (`ACTION_SENDTO` mailto) :** Prépare un email avec destinataire, objet et message type.
* **Copie rapide :** Clic sur le numéro de téléphone ou l'adresse email pour le copier dans le presse-papiers.

---

## 🔗 Contrat d'Échange de Données (`Intent` Extras)

Communication entre `MainActivity` et `DetailActivity` via les clés standardisées `GJ_EXPERT_*` :

* `GJ_EXPERT_NOM` (`String`)
* `GJ_EXPERT_SPECIALITE` (`String`)
* `GJ_EXPERT_TARIF` (`double`)
* `GJ_EXPERT_TELEPHONE` (`String`)
* `GJ_EXPERT_EMAIL` (`String`)
* `GJ_EXPERT_LATITUDE` (`double`)
* `GJ_EXPERT_LONGITUDE` (`double`)
* `GJ_EXPERT_DISPONIBLE` (`boolean`)
* `GJ_EXPERT_ICONE` (`int`)
* `GJ_EXPERT_POSITION` (`int`)
* `GJ_EXPERT_TOTAL` (`int`)

---

## ⚙️ Prérequis & Installation

1. Cloner le dépôt :
   ```bash
   git clone [https://github.com/noursatouri7-glitch/SOSIntervention.git](https://github.com/noursatouri7-glitch/SOSIntervention.git)
