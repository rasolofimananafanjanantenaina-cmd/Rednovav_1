REDNOVA V1.0 — projet Android de démarrage

CONTENU
- Interface Android rouge/noir.
- Champ de clé API masqué.
- Test réseau GET vers https://api.pr.social/api/v1/services?api_token=...
- Aucune clé API n'est intégrée au code.

IMPORTANT
1. La clé API précédemment partagée doit être révoquée et remplacée.
2. N'intègre jamais la clé directement dans le code source ou dans un APK distribué.
3. Ce projet n'est pas encore une APK compilée.
4. L'endpoint /services est le seul endpoint explicitement confirmé par la capture fournie.
   Il ne prouve pas l'existence d'une API de récupération/validation de tâches.
5. Avant d'ajouter les tâches, vérifier la documentation officielle et les règles PR.Social.
6. Les actions sociales doivent rester effectuées manuellement et conformément aux règles du service.

COMPILATION
Ouvrir le dossier REDNOVA_V1 dans Android Studio, installer Android SDK 35,
puis lancer Build > Build APK(s).
