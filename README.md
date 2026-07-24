Markdown
# 🟢 BounceTall (Redux) — Jeu de Labyrinthe Physique en Java / Swing

> **Projet de Programmation Orientée Objet** — Licence Informatique, Université Paris-Saclay.  

---

## 📌 Aperçu du Projet

| Interface & Menu | Moteur Physique & Collisions | Progression Inter-Niveaux |
| :---: | :---: | :---: |
| Page d'accueil Swing | Rebond vectoriel sur murs et coins | Téléporteurs & passages secrets |

### 🛠️ Fonctionnalités & Mécaniques de Jeu
- **Moteur physique réaliste** :
  - Intégration de la vitesse vectorielle $(v_x, v_y)$, frottements au sol ($f$) et accélération dynamique via la souris ($f_a$).
  - **Gestion avancée des collisions** : Rebond différencié sur les arêtes verticales/horizontales et rebond vectoriel précis sur les coins de cases (calcul de produit scalaire sur le vecteur d'impact).
- **Architecture de cases polymorphe** :
  - `CaseTraversable` : Sols neutres supportant le mouvement de la bille.
  - `CaseIntraversable` : Murs rigides provoquant le rebond élastique de la bille.
  - `CaseSecrete` : Case apparaissant comme un sol classique qui se révèle être un mur au contact (changement dynamique de couleur/comportement).
  - `Teleporteur` : Paires de téléporteurs interconnectés téléportant instantanément la bille.
  - `CaseTunnel` / `Sortie` : Zones d'arrivée chargeant le niveau suivant ou déclenchant l'écran de victoire finale.
- **Chargement dynamique de niveaux** :
  - Parsing de cartes textuelles (`laby1.txt`, `laby2.txt`, `laby3.txt`) définissant l'agencement du labyrinthe via une matrice de caractères (`#`, `_`, `0`, `S`, `T`, `M`, `P`).

