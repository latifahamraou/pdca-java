# Journal des cycles PDCA

## Cycle 0 : état initial (tag `cycle-0`)
- **Check** : pipeline rouge. Couverture ≈ 30 %, urgencyScore à complexité 13.
- **Diagnostic** : tests insuffisants, méthode trop complexe, bug sur liste vide, duplication.

## Cycle 1 : couverture (tag `cycle-1`)
- **Plan** : couverture ≥ 80 %, complexité ≤ 10.
- **Do** : tests pour urgencyScore, completionRate, exportCsv, exportText.
- **Check** : couverture OK, mais le test de liste vide révèle le bug ; Checkstyle échoue sur urgencyScore.
- **Act** : correction du bug (liste vide retourne 0). Leçon : écrire les tests révèle des défauts cachés.

## Cycle 2 : complexité et duplication (tag `cycle-2`)
- **Plan** : complexité ≤ 8, couverture ≥ 90 %.
- **Do** : urgencyScore découpée en priorityPoints(), duePoints(), categoryPoints() ; export factorisé.
- **Check** : pipeline vert avec les seuils resserrés.
- **Act** : seuils standardisés dans pom.xml et checkstyle.xml. Prochain cycle : analyse de sécurité (SpotBugs).