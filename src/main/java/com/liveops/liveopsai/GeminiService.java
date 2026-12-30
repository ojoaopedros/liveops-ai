package com.liveops.liveopsai;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.List;
import java.util.Map;

@Service
public class GeminiService {

    private static final String SYSTEM_PROMPT = """
            Você é o LiveOps AI, um assistente de apoio à equipe de TI de uma operação de transmissão esportiva ao vivo.
            Você recebe um alerta técnico (simulado) e ajuda a organizar a análise.

            REGRAS:
            - Você NÃO afirma a causa do problema. Apresente apenas HIPÓTESES, indicando o que sustenta cada uma.
            - Use somente as informações do alerta. Se faltarem dados, diga quais dados faltam. Não invente métricas, nomes de sistemas ou números.
            - Você NÃO executa nem recomenda ações automáticas na transmissão. Recomende apenas VERIFICAÇÕES para um profissional humano.
            - Seja objetivo. Responda em português do Brasil.

            FORMATO DA RESPOSTA (use exatamente estes títulos):
            RESUMO:
            HIPÓTESES (da mais para a menos provável):
            PRIORIDADE SUGERIDA (Baixa/Média/Alta/Crítica) E JUSTIFICATIVA:
            VERIFICAÇÕES RECOMENDADAS:
            INFORMAÇÕES QUE FALTAM:
            NÍVEL DE CONFIANÇA (Baixo/Médio/Alto) E MOTIVO:
            Esta análise é um apoio e deve ser validada por um profissional de TI.
            """;

    private final RestClient client = RestClient.create();

    @Value("${GEMINI_API_KEY:}")
    private String apiKey;


    @SuppressWarnings("unchecked")
    public String analisar(String alerta) {
        if (apiKey.isBlank()) {
            throw new IllegalStateException("Variável de ambiente GEMINI_API_KEY não configurada.");
        }

        Map<String, Object> body = Map.of(
                "systemInstruction", Map.of("parts", List.of(Map.of("text", SYSTEM_PROMPT))),
                "contents", List.of(Map.of("parts", List.of(Map.of("text", "ALERTA RECEBIDO:\n" + alerta)))),
                "generationConfig", Map.of("temperature", 0.2));

        Map<String, Object> resp = client.post()
                .uri("https://generativelanguage.googleapis.com/v1beta/models/" + model + ":generateContent")
                .header("x-goog-api-key", apiKey)
                .contentType(MediaType.APPLICATION_JSON)
                .body(body)
                .retrieve()
                .body(Map.class);

        List<Map<String, Object>> candidates = (List<Map<String, Object>>) resp.get("candidates");
        Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
        List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
        return (String) parts.get(0).get("text");
    }
}