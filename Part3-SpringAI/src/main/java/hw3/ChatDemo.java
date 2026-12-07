package hw3;

import java.util.Scanner;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.stereotype.Component;

@Component 
public class ChatDemo {
    private final OpenAiChatModel model;
    
    public ChatDemo(OpenAiChatModel model) {
        this.model = model;
    }

    public void run(Scanner scanner) {
        System.out.println("Enter a question: ");
        String prompt = scanner.nextLine();

        String response = model.call(prompt);
        System.out.println("\nChatModel Response: ");
        System.out.println(response);
    }

}