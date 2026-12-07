package hw3;

import java.util.Scanner;

import org.springframework.ai.moderation.ModerationPrompt;
import org.springframework.ai.moderation.ModerationResponse;
import org.springframework.ai.openai.OpenAiModerationModel;
import org.springframework.ai.openai.OpenAiModerationOptions;
import org.springframework.stereotype.Component;

@Component
public class ModerationDemo {

    private final OpenAiModerationModel model;

    public ModerationDemo(OpenAiModerationModel model) {
        this.model = model;
    }

    public void run(Scanner scanner) {
        System.out.print("Enter text to moderate: ");
        String text = scanner.nextLine();

        ModerationResponse response = model.call(
                new ModerationPrompt(
                        text,
                        OpenAiModerationOptions.builder()
                                .model("omni-moderation-latest")
                                .build()));

        var moderation = response.getResult().getOutput();

        System.out.println("\nModerationModel result:");

        moderation.getResults().forEach(result -> {
            System.out.println("Flagged: " + result.isFlagged());
            System.out.println("Categories: " + result.getCategories());
        });
    }
}