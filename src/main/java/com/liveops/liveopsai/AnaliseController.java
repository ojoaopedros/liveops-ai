package com.liveops.liveopsai;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class AnaliseController {

    private final GeminiService gemini;

    public AnaliseController(GeminiService gemini) {
        this.gemini = gemini;
    }

    @PostMapping("/analisar")
    public ResponseEntity<Map<String, String>> analisar(@Valid @RequestBody AnalisarRequest req) {
        try {
            return ResponseEntity.ok(Map.of("analise", gemini.analisar(req.alerta())));
        } catch (Exception e) {
            return ResponseEntity.status(502).body(Map.of("erro", "Falha ao consultar a IA: " + e.getMessage()));
        }
    }
}