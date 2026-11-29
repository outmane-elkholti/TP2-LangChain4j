# Utilisation de l'intelligence artificielle

**Outil utilisé :** ChatGPT

## 1. Test 4 — Timeout du modèle d'embedding

- **Problème rencontré :** Une exception `TimeoutException` lors de l'utilisation du modèle d'embedding de Google.
- **Raison de l'utilisation de l'IA :** Comprendre l'origine de l'exception et trouver une solution.
- **Réponse de l'IA :** Augmenter le délai d'attente de 100 millisecondes à 10 secondes avec `timeout(Duration.ofSeconds(10))`.
- **Ce que j'ai appris :** Un modèle distant nécessite un temps de réponse qui dépend notamment du réseau et du traitement effectué par le serveur.

## 2. Test 5 — Dépendances Maven

- **Problème rencontré :** Une erreur de compilation dans le Test 4 après avoir commenté la dépendance BGE pour utiliser Easy RAG.
- **Raison de l'utilisation de l'IA :** Comprendre pourquoi le projet ne compilait plus.
- **Réponse de l'IA :** Commenter temporairement le code du Test 4 qui utilise la dépendance BGE.
- **Ce que j'ai appris :** La suppression d'une dépendance Maven empêche la compilation des classes qui utilisent les composants de cette dépendance.

## 3. Test 7 — Erreur lors de l'utilisation des outils

- **Problème rencontré :** Une erreur HTTP 400 lors d'une question concernant une ville inexistante.
- **Raison de l'utilisation de l'IA :** Comprendre le message d'erreur retourné par l'API Gemini.
- **Réponse de l'IA :** Relancer le programme avec un historique vide afin de vérifier si le problème est lié à la mémoire conversationnelle.
- **Ce que j'ai appris :** L'ordre des messages échangés entre le LLM et l'application est important lors de l'utilisation des outils. Le test a fonctionné après le redémarrage, mais la cause exacte de l'erreur n'a pas été confirmée.
