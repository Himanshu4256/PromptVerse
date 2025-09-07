package com.intelligence.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.*;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map;

@RestController
@RequestMapping("/api/chat")
@CrossOrigin(origins = "http://localhost:3000")
public class ChatController {

    private static final Logger logger = LoggerFactory.getLogger(ChatController.class);

    @PostMapping
    public ResponseEntity<String> chat(@RequestBody Map<String, String> body) throws IOException {
        String prompt = body.get("prompt");
        logger.info("Received prompt: {}", prompt);

        // Call Ollama
        URL url = new URL("http://localhost:11434/api/generate");
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("POST");
        conn.setRequestProperty("Content-Type", "application/json");
        conn.setDoOutput(true);

        String jsonInput = "{ \"model\": \"mistral\", \"prompt\": \"" + prompt + "\" }";
        logger.debug("Sending to Ollama: {}", jsonInput);

        try (OutputStream os = conn.getOutputStream()) {
            byte[] input = jsonInput.getBytes("utf-8");
            os.write(input, 0, input.length);
        }

        // Read Ollama streaming response
        BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"));
        StringBuilder finalText = new StringBuilder();
        String line;

        while ((line = br.readLine()) != null) {
            // Each line is a JSON object → parse it
            try {
                com.fasterxml.jackson.databind.JsonNode jsonNode =
                        new com.fasterxml.jackson.databind.ObjectMapper().readTree(line);

                if (jsonNode.has("response")) {
                    finalText.append(jsonNode.get("response").asText());
                }
            } catch (Exception e) {
                logger.error("Error parsing JSON line: {}", line, e);
            }
        }

        String cleanResponse = finalText.toString().trim();
        logger.info("Final response: {}", cleanResponse);

        return ResponseEntity.ok(cleanResponse);
    }

}