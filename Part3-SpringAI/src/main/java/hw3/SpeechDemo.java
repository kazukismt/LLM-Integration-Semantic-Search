package hw3;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Scanner;

import org.springframework.ai.openai.OpenAiAudioSpeechModel;
import org.springframework.stereotype.Component;

@Component
public class SpeechDemo {

    private final OpenAiAudioSpeechModel model;

    public SpeechDemo(OpenAiAudioSpeechModel model) {
        this.model = model;
    }

    public void run(Scanner scanner) throws Exception {
        System.out.print("Enter text for speech: ");
        String text = scanner.nextLine();

        byte[] audio = model.call(text);

        Path output = Path.of("speech-output.mp3");
        Files.write(output, audio);

        System.out.println("Speech generated successfully!");
        System.out.println("Saved to: " + output.toAbsolutePath());
    }
}