package info.interview.service;

import org.springframework.ai.ollama.OllamaChatModel;
import org.springframework.stereotype.Service;

@Service
public class AIService {

    // Spring сам создаст OllamaChatModel из application.yml
    private final OllamaChatModel chatModel;

    public AIService(OllamaChatModel chatModel) {
        this.chatModel = chatModel;
    }

    public String analyzeQuestion(String question) {
        System.out.println("Запрос к phi3:mini...");

        String prompt = """
        Ты — эксперт по оценке кандидатов на позицию Business Analyst.
        Вопрос: "Что такое REST?"
        Ответ кандидата: "%s"

        Проанализируй ответ по следующим критериям:
        - Техническая точность
        - Полнота (упоминание HTTP-методов, ресурсов, статус-кодов, statelessness)
        - Ясность формулировок

        Ответь в формате:
        Оценка: [число от 0 до 100]
        Комментарий: [краткий анализ и рекомендации]
        """.formatted(question);
        String response = chatModel.call(prompt);

        System.out.println("Ответ: " + response);
        return response;
    }
}
