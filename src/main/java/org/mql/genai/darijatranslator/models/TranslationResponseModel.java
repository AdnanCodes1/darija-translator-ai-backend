package org.mql.genai.darijatranslator.models;

public class TranslationResponseModel {

    private String originalText;
    private String latinScript;
    private String arabicScript;
    private String rawOutput;

    public TranslationResponseModel() {
    }

    public TranslationResponseModel(String originalText, String latinScript, String arabicScript, String rawOutput) {
        this.originalText = originalText;
        this.latinScript = latinScript;
        this.arabicScript = arabicScript;
        this.rawOutput = rawOutput;
    }

    public String getOriginalText() {
        return originalText;
    }

    public void setOriginalText(String originalText) {
        this.originalText = originalText;
    }

    public String getLatinScript() {
        return latinScript;
    }

    public void setLatinScript(String latinScript) {
        this.latinScript = latinScript;
    }

    public String getArabicScript() {
        return arabicScript;
    }

    public void setArabicScript(String arabicScript) {
        this.arabicScript = arabicScript;
    }

    public String getRawOutput() {
        return rawOutput;
    }

    public void setRawOutput(String rawOutput) {
        this.rawOutput = rawOutput;
    }
}
