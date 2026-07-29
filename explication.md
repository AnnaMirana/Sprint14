# Sprint 14 — Validation par annotation + gestion des erreurs

**Preuve dans le code :** `README.md` du projet test-framework (`setUrlError`,
prefixes `default_`/`error_`) + commentaires `/* Sprint 13 et Sprint 14 */`,
`/* Sprint 14 */` dans `Outil.java`.

**Ce qu'apporte ce sprint :** `Required.java`, `Numeric.java`, `Email.java`,
`Date.java` (annotations de validation) + `DataAndException.java` (collecte des
erreurs) + `Validateur.java` (reproduit `checkTypeAttribut`/`setErreurAndException`).

**Ce test reproduit exactement ton test reel** (nom vide + email invalide) —
les messages d'erreur generes sont identiques a ceux que tu as vus dans ton
navigateur.

**Pour tester :** `cd sprint14/test && javac *.java && java TestSprint14`
 
