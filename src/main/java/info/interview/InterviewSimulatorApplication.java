package info.interview;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class InterviewSimulatorApplication {

    public static void main(String[] args) {
        SpringApplication.run(InterviewSimulatorApplication.class, args);
    }

    // Spring сам создаст OllamaChatModel из application.yml
//    private final OllamaChatModel chatModel;
//
//    public InterviewSimulatorApplication(OllamaChatModel chatModel) {
//        this.chatModel = chatModel;
//    }

//    @Bean
//    public CommandLineRunner run() {
//        return args -> {
//            System.out.println("Запрос к phi3:mini...");
//            String response = chatModel.call("Оцени ответ: 'REST — это архитектурный стиль'.");
//            System.out.println("Ответ: " + response);
//        };
//    }
}