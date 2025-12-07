package info.interview.controller;

import info.interview.service.AIService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class InterviewController {

    private final AIService aiService;

    public InterviewController(AIService aiService) {
        this.aiService = aiService;
    }

    @GetMapping("/")
    public String home() {
        return "index";
    }

    @PostMapping("/start")
    public String start(@RequestParam String name,@RequestParam String answer, Model model) {
        String result = aiService.analyzeQuestion(answer);
        model.addAttribute("name", name);
        model.addAttribute("answer", answer);
        model.addAttribute("result", result);
        return "answer";
    }
}
