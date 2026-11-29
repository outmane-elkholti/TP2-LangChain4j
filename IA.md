# Utilisation de l'intelligence artificielle

**Outil utilisé :** ChatGPT

**Projet :** TP2 — LangChain4j

## 1. Test 4 — Timeout du modèle d'embedding

- **Problème rencontré :** Une exception `TimeoutException` lors de l'utilisation du modèle d'embedding de Google.
- **Raison de l'utilisation de l'IA :** Comprendre l'origine de l'exception et trouver une solution.
- **Prompt envoyé :** [Insérer le message initial contenant l'erreur TimeoutException.]
- **Réponse de l'IA :** Augmenter le délai d'attente de 100 millisecondes à 10 secondes :

  `timeout(Duration.ofSeconds(10))`

- **Ce que j'ai appris :** Un modèle d'embedding distant nécessite un temps de réponse qui dépend notamment du réseau et du traitement effectué par le serveur.

## 2. Test 5 — Gestion des dépendances Maven

- **Problème rencontré :** Une erreur de compilation dans le Test 4 après avoir commenté la dépendance BGE pour utiliser Easy RAG.
- **Raison de l'utilisation de l'IA :** Comprendre pourquoi le projet ne compilait plus.
- **Prompt envoyé :** [Insérer le message initial contenant l'erreur de compilation liée au modèle BGE.]
- **Réponse de l'IA :** Commenter temporairement le code du Test 4 afin de poursuivre les tests avec Easy RAG.
- **Ce que j'ai appris :** La désactivation d'une dépendance Maven empêche la compilation des classes qui utilisent les composants de cette dépendance.

## 3. Test 7 — Intégration des outils météorologiques

- **Problème rencontré :** Intégrer les deux méthodes fournies par le professeur dans une même classe et rendre le deuxième outil accessible au LLM.
- **Raison de l'utilisation de l'IA :** Comprendre les annotations nécessaires et vérifier l'intégration des deux outils.
- **Prompt envoyé :** Transmission du code de la méthode `getCoordonnees()` fourni par le professeur, suivie de la demande : « attend attend donne moi le code complet ».
- **Réponse de l'IA :** Proposition d'une classe `MeteoTool` regroupant les deux méthodes, avec les annotations `@Tool` et `@P` nécessaires pour la méthode `getCoordonnees()`.
- **Ce que j'ai appris :** L'annotation `@Tool` permet de rendre une méthode accessible au LLM. L'annotation `@P` décrit ses paramètres. LangChain4j peut détecter plusieurs outils dans une même classe.

## 4. Test 7 — Erreur HTTP 400

- **Problème rencontré :** Une erreur HTTP 400 lors d'une question concernant une ville inexistante, après plusieurs échanges avec le LLM.
- **Raison de l'utilisation de l'IA :** Comprendre l'erreur retournée par l'API Gemini.
- **Prompt envoyé :** Transmission des résultats de la console contenant notamment le message d'erreur suivant :

  `400 INVALID_ARGUMENT. Please ensure that function call turn comes immediately after a user turn or after a function response turn.`

- **Réponse de l'IA :** Relancer le programme avec un historique vide afin de vérifier si le problème pouvait être lié à la mémoire conversationnelle.
- **Ce que j'ai appris :** L'ordre des messages échangés entre le LLM et l'application est important lors de l'utilisation des outils. Le test a fonctionné après le redémarrage, mais la cause exacte de l'erreur n'a pas été confirmée.

## 5. Test 7 — Analyse du logging

- **Problème rencontré :** Comprendre les différents échanges entre l'application Java et le LLM lors de l'utilisation successive des deux outils.
- **Raison de l'utilisation de l'IA :** Identifier les parties importantes des logs et comprendre leur rôle.
- **Prompt envoyé :** Transmission du fichier contenant les logs générés par l'exécution de `Test7Outils`.
- **Réponse de l'IA :** Identification des trois requêtes et des trois réponses échangées entre l'application et Gemini. L'analyse a également révélé une ambiguïté géographique concernant la ville de Londres, corrigée lors d'un nouveau test en précisant « London, United Kingdom ».
- **Ce que j'ai appris :** Le logging permet de comprendre les appels d'outils, de vérifier les arguments transmis, de détecter certaines erreurs et d'analyser la consommation de tokens. La combinaison des deux outils dans une seule méthode Java pourrait également réduire le nombre d'échanges avec le LLM.

## 6. Vérification du projet

- **Problème rencontré :** Vérifier l'organisation et la configuration finale du projet avant sa remise.
- **Raison de l'utilisation de l'IA :** Obtenir une relecture du dépôt GitHub.
- **Prompt envoyé :** « revoit encore une fois mon depot et dis moi si tout est bon ».
- **Réponse de l'IA :** Vérification des classes Java, des dépendances Maven, de la configuration du logging et des fichiers du projet. Recommandation de vérifier la compilation finale avec `mvn clean compile`.
- **Ce que j'ai appris :** Il est important de vérifier la structure du dépôt, la compilation du projet et l'absence de clés API directement dans le code avant de partager un projet.
