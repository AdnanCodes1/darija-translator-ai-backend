package org.mql.genai.darijatranslator.services;

import com.google.genai.Client;
import com.google.genai.types.GenerateContentResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    private final Client geminiClient;
    private final String model;

    public GeminiService(Client geminiClient, @Value("${gemini.model}") String model) {
        this.geminiClient = geminiClient;
        this.model = model;
    }

    public String geminiTranslateEngToDarija (String text) {

        String prompt = """
        Translate the following text into Moroccan Darija (Moroccan Arabic).

        Requirements:
        1. Provide the translation directly, without explanations or introductions.
        2. First, write the Darija translation using Latin characters and numbers
           (Moroccan Arabizi, e.g. 3, 7, 9).
        3. Then, write the same translation using Arabic script.git 
        4. Use natural, everyday Moroccan Darija, not Modern Standard Arabic.
        5. Preserve the original meaning and tone.

        Format your response exactly like this:

        Latin: [Darija in Latin characters and numbers]
        Arabic: [Darija in Arabic script]

        Text to translate:
        %s
        """.formatted(text);

        GenerateContentResponse response =
                geminiClient.models.generateContent(
                        model,
                        prompt,
                        null
                );

        return response.text();


    }
}
