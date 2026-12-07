package hw3;

import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Base64;
import java.util.Scanner;

import org.springframework.ai.image.ImagePrompt;
import org.springframework.ai.image.ImageResponse;
import org.springframework.ai.openai.OpenAiImageModel;
import org.springframework.ai.openai.OpenAiImageOptions;
import org.springframework.stereotype.Component;

@Component
public class ImageDemo {
    private final OpenAiImageModel model;

    public ImageDemo(OpenAiImageModel model) {
        this.model = model;
    }

    public void run(Scanner scanner) throws Exception {
        System.out.print("Enter image description: ");
        String description = scanner.nextLine();

        ImageResponse response = model.call(new ImagePrompt(description));

        var image = response.getResult().getOutput();

        Path output = Path.of("generated-image.png");

        if (image.getB64Json() != null) {
            byte[] bytes = Base64.getDecoder().decode(image.getB64Json());
            Files.write(output, bytes);
            System.out.println("Image saved: " + output.toAbsolutePath());
        } else if (image.getUrl() != null) {
            byte[] bytes = URI.create(image.getUrl()).toURL().openStream().readAllBytes();
            Files.write(output, bytes);
            System.out.println("Image saved: " + output.toAbsolutePath());
        } else {
            System.out.println("No image data returned.");
        }
    }
}