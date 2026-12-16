# TODO avant de merger cette PR

L'app GitHub Muse n'a pas la permission **Workflows**, elle ne peut donc pas
creer ni modifier de fichiers dans `.github/workflows/` (erreur 403).
Les deux workflows sont deposes ici, dans `ci-workflows-to-move/`, a deplacer
manuellement avant de merger.

## A faire

1. Deplacer `ci-workflows-to-move/release.yml` vers `.github/workflows/release.yml`
   - Sur FarmersDelight : nouveau fichier.
   - Sur AdventureCraft : remplace l'ancien `release.yml` (JDK 11, actions depreciees).
2. Deplacer `ci-workflows-to-move/build.yml` vers `.github/workflows/build.yml`
   - Sur FarmersDelight : remplace le `build.yml` existant (retrait du declencheur
     release, actions v4, temurin).
   - Sur AdventureCraft : nouveau fichier.
3. Supprimer le dossier `ci-workflows-to-move/` et ce `TODO.md`.
4. Verifier que la CI passe sur la PR, puis merger.

## Ce que fait la release automatique

- Declenchee a la publication d'une release GitHub.
- Version = tag de la release sans le `v` (passe via `-PversionOverride`,
  deja en place dans `build.gradle.kts` de cette PR).
- Build `./gradlew test addonJar`, jar joint a la release.
- Dependabot hebdomadaire (Gradle + GitHub Actions) deja en place dans cette PR,
  il propose des PR, il ne merge rien tout seul.
