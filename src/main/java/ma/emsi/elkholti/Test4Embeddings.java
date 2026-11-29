/*
package ma.emsi.elkholti;

import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.model.embedding.onnx.bgesmallenv15.BgeSmallEnV15EmbeddingModel;
import dev.langchain4j.model.google.genai.GoogleGenAiEmbeddingModel;
import dev.langchain4j.data.embedding.Embedding;
import dev.langchain4j.model.output.Response;
import dev.langchain4j.store.embedding.CosineSimilarity;

import java.time.Duration;

public class Test4Embeddings {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        // Modèle d'embeddings intégré
        EmbeddingModel modeleLocal =
                new BgeSmallEnV15EmbeddingModel();

        // Modèle d'embeddings externe Google
        EmbeddingModel modeleGoogle =
                GoogleGenAiEmbeddingModel.builder()
                        .apiKey(cle)
                        .modelName("gemini-embedding-001")
                        .taskType(
                                GoogleGenAiEmbeddingModel.TaskTypeEnum.SEMANTIC_SIMILARITY
                        )
                        .timeout(Duration.ofSeconds(10))
                        .build();

        String[][] phrases = {
                {
                        "Je suis étudiant en intelligence artificielle.",
                        "Je fais des études en intelligence artificielle."
                },
                {
                        "J'aime programmer en Java.",
                        "Je déteste programmer en Java."
                },
                {
                        "Le Machine Learning permet de faire des prédictions.",
                        "Le soleil brille aujourd'hui."
                },
                {
                        "Python est un langage de programmation.",
                        "Java est un langage de programmation."
                },
                {
                        "Le chat dort sur le canapé.",
                        "Le chien dort sur le canapé."
                },
                {
                        "The weather is nice today.",
                        "It is a beautiful sunny day."
                }
        };

        for (int i = 0; i < phrases.length; i++) {

            String phrase1 = phrases[i][0];
            String phrase2 = phrases[i][1];

            // Embeddings du modèle local
            Response<Embedding> reponse1 = modeleLocal.embed(phrase1);
            Response<Embedding> reponse2 = modeleLocal.embed(phrase2);

            Embedding emb1 = reponse1.content();
            Embedding emb2 = reponse2.content();

            double similariteLocale =
                    CosineSimilarity.between(emb1, emb2);

            // Embeddings du modèle Google
            Response<Embedding> reponseGoogle1 =
                    modeleGoogle.embed(phrase1);

            Response<Embedding> reponseGoogle2 =
                    modeleGoogle.embed(phrase2);

            Embedding embGoogle1 = reponseGoogle1.content();
            Embedding embGoogle2 = reponseGoogle2.content();

            double similariteGoogle =
                    CosineSimilarity.between(embGoogle1, embGoogle2);

            // Affichage des résultats
            System.out.println("Couple " + (i + 1));
            System.out.println("Phrase 1 : " + phrase1);
            System.out.println("Phrase 2 : " + phrase2);
            System.out.println("Similarité locale : " + similariteLocale);
            System.out.println("Similarité Google : " + similariteGoogle);
            System.out.println();
        }
    }
}*/
