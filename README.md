# System Dashboard - Lab Android sur le Multi-threading

## Présentation
Ce projet est une démonstration technique du traitement asynchrone sous Android. Il explore la distinction critique entre l'**UI Thread** (Thread principal) et les **Worker Threads** (Threads de fond), offrant un guide pratique sur l'exécution d'opérations intensives sans compromettre la réactivité de l'application.

L'application arbore une interface "System Dashboard" avec une esthétique sombre et des accents contrastés, simulant un outil de diagnostic professionnel.

## Concepts Techniques

### 1. UI Thread (Main Thread)
Sous Android, l'UI Thread est responsable de la distribution des événements aux widgets de l'interface utilisateur, y compris le dessin de l'écran et la réponse aux interactions.
- **Contrainte :** Ne jamais bloquer l'UI thread avec des opérations longues (Réseau, E/S disque, Calculs lourds).
- **Conséquence :** Un blocage de plus de 5 secondes déclenche une boîte de dialogue **ANR (Application Not Responding)**.

### 2. Worker Threads
Les threads de fond sont utilisés pour les tâches lourdes. Ce projet démontre :
- **Multi-threading manuel :** Utilisation de `new Thread(Runnable).start()` pour les tâches de fond basiques.
- **Synchronisation UI :** Utilisation de `Handler(Looper.getMainLooper()).post(Runnable)` pour mettre à jour l'interface en toute sécurité depuis un thread de fond.

### 3. AsyncTask (Approche Pédagogique)
Bien que dépréciée dans le développement Android moderne au profit des Coroutines ou d'ExecutorService, `AsyncTask` reste un concept fondamental pour comprendre le cycle de vie des tâches en arrière-plan :
- `onPreExecute()` : Initialisation de l'UI.
- `doInBackground()` : Travail en arrière-plan.
- `onProgressUpdate()` : Retour d'information UI en temps réel.
- `onPostExecute()` : Livraison du résultat final.

## Fonctionnalités
- **Init Worker Thread :** Simule le chargement de ressources via un thread manuel.
- **Run Async Compute :** Effectue des calculs mathématiques intensifs avec un suivi de progression en temps réel.
- **Ping UI Thread :** Un outil de diagnostic pour vérifier que l'interface reste interactive pendant les traitements de fond.

## Style Visuel
- **Fond :** `#121212` (Deep Space)
- **Accent Principal :** `#00E5FF` (Electric Blue)
- **Modèle UI :** Utilisation de Material3 CardViews pour une mise en page modulaire.

---

## Démonstration du Projet
La vidéo de démonstration se trouve dans le dossier local du projet :


https://github.com/user-attachments/assets/f58bebe6-5ea3-47da-ac8a-d3d4b96b2922



> *Ce lab a été développé dans le cadre d'un module technique sur la performance et le multi-threading Android.*
