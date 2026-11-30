package org.mql.genai.darijatranslator.controllers;

import org.mql.genai.darijatranslator.models.RequestModel;
import org.mql.genai.darijatranslator.models.ResponseModel;
import org.mql.genai.darijatranslator.models.TranslationResponseModel;
import org.mql.genai.darijatranslator.services.GeminiService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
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

    @PostMapping
    public ResponseEntity<ResponseModel<TranslationResponseModel>> translate(@RequestBody RequestModel request) {
        if (request == null || request.getText() == null || request.getText().isBlank()) {
            return ResponseEntity.badRequest()
                    .body(ResponseModel.error("Text to translate cannot be empty"));
        }
        TranslationResponseModel translation = geminiService.translate(request);
        return ResponseEntity.ok(ResponseModel.success("Translation completed successfully", translation));
    }
}
