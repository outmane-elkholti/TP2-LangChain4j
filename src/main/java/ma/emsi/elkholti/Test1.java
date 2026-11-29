package ma.emsi.elkholti;

import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.google.genai.GoogleGenAiChatModel;

public class Test1 {

    public static void main(String[] args) {

        String cle = System.getenv("GEMINI_KEY");

        ChatModel modele = GoogleGenAiChatModel.builder()
                .apiKey(cle)
                .modelName("gemini-3.5-flash-lite")
                .temperature(0.7)
                .build();

        /* Test1
        String reponse = modele.chat("Quelle est la capitale du Maroc ?");

        System.out.println(reponse);
        */

        /* Test2
        String reponse = modele.chat("Quelle heure est-il actuellement ?");

        System.out.println(reponse);
        */

        /*Test3
        String reponse1 = modele.chat("Bonjour, je m'appelle Outmane EL KHOLTI.");
        System.out.println(reponse1);

        String reponse2 = modele.chat("Quel est mon nom ?");
        System.out.println(reponse2);
         */

        //Test sans Rag
        String reponse = modele.chat("Comment s'appelle le chat de Pierre ?");
        System.out.println(reponse);


    }
}