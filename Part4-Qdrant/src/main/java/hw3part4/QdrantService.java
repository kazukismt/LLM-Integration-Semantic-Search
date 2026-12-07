package hw3part4;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.ai.document.Document;
import org.springframework.ai.vectorstore.SearchRequest;
import org.springframework.ai.vectorstore.VectorStore;
import org.springframework.stereotype.Service;

import io.qdrant.client.QdrantClient;
import io.qdrant.client.grpc.Points.ScrollPoints;

@Service
public class QdrantService {

    private static final String COLLECTION_NAME = "book1";
    private final VectorStore vectorStore;
    private final QdrantClient qdrantClient;

    public QdrantService(VectorStore vectorStore, QdrantClient qdrantClient) {
        this.vectorStore = vectorStore;
        this.qdrantClient = qdrantClient;
    }

    // Convert text chunks into documents and save to Qdrant
    public void saveBook(List<String> chunks, String bookTitle) {

        List<Document> documents = new ArrayList<>();

        for (int i = 0; i < chunks.size(); i++) {

            Document document = new Document(
                    chunks.get(i),
                    Map.of(
                            "book", bookTitle,
                            "chunk", i + 1));

            documents.add(document);
        }

        // Insert documents in batches to avoid large requests
        int batchSize = 20;

        for (int i = 0; i < documents.size(); i += batchSize) {

            int end = Math.min(i + batchSize, documents.size());

            vectorStore.add(documents.subList(i, end));

            System.out.println(
                    "Inserted " + end + "/" + documents.size() + " chunks");
        }

        System.out.println("Book successfully saved to Qdrant!");
    }

    // Search similar passages
    public void search(String query) {

        SearchRequest request = SearchRequest.builder()
                .query(query)
                .topK(5)
                .build();

        List<Document> results = vectorStore.similaritySearch(request);

        if (results == null || results.isEmpty()) {
            System.out.println("No matching results found.");
            return;
        }

        System.out.println("\nSearch results:");

        for (int i = 0; i < results.size(); i++) {

            Document document = results.get(i);

            System.out.println("\nResult " + (i + 1));
            System.out.println("Chunk: "
                    + document.getMetadata().get("chunk"));
            System.out.println("Score: " + document.getScore());
            System.out.println("Text: " + document.getText());
        }
    }

    public boolean hasBookData() throws Exception {

        var request = ScrollPoints.newBuilder()
                .setCollectionName(COLLECTION_NAME)
                .setLimit(1)
                .build();

        var response = qdrantClient.scrollAsync(request).get();

        return !response.getResultList().isEmpty();
    }
}
