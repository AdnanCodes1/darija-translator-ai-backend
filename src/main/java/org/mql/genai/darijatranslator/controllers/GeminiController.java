package org.mql.genai.darijatranslator.controllers;

import org.mql.genai.darijatranslator.services.GeminiService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/translate")
public class GeminiController {

    private final GeminiService geminiService;

    public GeminiController(GeminiService geminiService) {
        this.geminiService = geminiService;
    }

    @GetMapping
    public String geminiEngToDarija(@RequestBody String text) {
        return geminiService.geminiTranslateEngToDarija(text);
    }

}
