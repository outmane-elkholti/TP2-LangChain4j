package ma.emsi.elkholti;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;
import dev.langchain4j.data.message.UserMessage;
import dev.langchain4j.model.chat.response.ChatResponse;
import dev.langchain4j.model.output.TokenUsage;

public class Test2Couts {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        /*UserMessage message = UserMessage.from(
                "Quelle est la capitale du Maroc ?"
        );*/

        UserMessage message = UserMessage.from(
                "Je dois partir dans 2 jours à Paris ; j'y resterai 3 jours. Est-ce que je dois mettre un parapluie dans mes valises ?"
        );

        ChatResponse reponse = modele.chat(message);

        String texteReponse = reponse.aiMessage().text();
        System.out.println(texteReponse);

        TokenUsage usage = reponse.tokenUsage();

        int totalTokens = usage.totalTokenCount();
        int inputTokens = usage.inputTokenCount();
        int outputTokens = usage.outputTokenCount();

        System.out.println("Input tokens : " + inputTokens);
        System.out.println("Output tokens : " + outputTokens);
        System.out.println("Total tokens : " + totalTokens);

        double prixInput = 0.30;
        double prixOutput = 2.50;

        double cout = (inputTokens * prixInput
                + outputTokens * prixOutput) / 1_000_000;

        System.out.printf("Coût de la requête : %.8f $%n", cout);

        double nombreRequetes = 1.0 / cout;

        System.out.println("Nombre de requêtes pour 1 dollar : "
                + (long) Math.ceil(nombreRequetes));
    }
}