# GitHub Actions : pipeline CI/CD complet pour Spring Boot

Le code de la vidéo [GitHub Actions : pipeline CI/CD complet pour Spring Boot](https://youtu.be/7TQ2NFFCBw0) (chaîne [ItSkillsMaker](https://www.youtube.com/@ItSkillsMaker)).

Une petite boutique Spring Boot, et le pipeline qui la teste puis publie son image Docker. Tout est dans [`.github/workflows/ci.yml`](.github/workflows/ci.yml).

## Ce que fait le pipeline

| Job | Quand | Ce qu'il fait |
|---|---|---|
| `tests` | à chaque pull request, et à chaque push sur `main` | `mvn verify` : tests unitaires, puis tests d'intégration sur un vrai PostgreSQL (Testcontainers). Envoie le jar testé. |
| `image` | sur `main` seulement, si `tests` est vert | récupère ce jar, construit l'image Docker et la publie sur `ghcr.io` |

## Les pièges évités

| Dans le fichier | Sans ça |
|---|---|
| `shell: bash` | `mvn verify \| tee tests.log` reste **vert** quand les tests échouent (pas de `pipefail`) |
| `actions/checkout` | la machine est vide : « there is no POM in this directory » |
| `java-version: 25` | la version de Java dépend de l'image `ubuntu-latest` du moment |
| `cache: maven` | toutes les dépendances sont retéléchargées à chaque pipeline |
| `upload-artifact` / `download-artifact` | le jar du premier job n'existe pas dans le deuxième : autre job, autre machine |
| `packages: write` | le registre refuse l'image, le jeton ne peut que lire |
| `login-action@<commit>` | une étiquette de version peut être déplacée vers un autre code |

## Lancer les tests chez toi

Il faut un JDK 25, Maven et Docker démarré :

```bash
mvn verify
```

## Ton exercice

1. Fais un fork du projet, puis active les pipelines dans l'onglet **Actions** de ton fork (GitHub les désactive par défaut dans un fork).
2. Dans `PrixService.java`, casse le calcul de la remise (un `+` à la place du `-`) et pousse sur `main` : le job `tests` passe au rouge, `image` est ignoré.
3. Dans `ci.yml`, enlève le bloc `defaults` avec `shell: bash`, et pousse encore. De quelle couleur est le job `tests` ?

Dis-moi en commentaire de la vidéo ce que tu vois, puis remets tout en place.
