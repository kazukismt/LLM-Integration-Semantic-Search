package hw3;

import org.springframework.ai.document.Document;
import org.springframework.ai.openai.OpenAiEmbeddingModel;
import org.springframework.stereotype.Component;

@Component 
public class DocumentEmbeddingDemo {
    private final OpenAiEmbeddingModel model;

    public DocumentEmbeddingDemo(OpenAiEmbeddingModel model) {
        this.model = model;
    }

    public void run() {

        Document document = new Document("I love machine learning.");

        float[] vector = model.embed(document);

        
        System.out.println("Document: " + document.getText());
        System.out.println("Vector dimension: " + vector.length);

        for (int i = 0; i < Math.min(10, vector.length); i++) {
            System.out.println("[" + i + "] " + vector[i]);
        }
    }

}