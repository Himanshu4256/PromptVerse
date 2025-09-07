package com.intelligence.model;

import java.net.HttpURLConnection;
import java.net.URL;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;

public class OllamaExample {
//    public static void main(String[] args) {
//        try {
//            // API endpoint
//            URL url = new URL("http://localhost:11434/api/generate");
//            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
//
//            // Setup request
//            conn.setRequestMethod("POST");
//            conn.setRequestProperty("Content-Type", "application/json");
//            conn.setDoOutput(true);
//
//            // Question / prompt goes here
//            String jsonInput = "{ \"model\": \"mistral\", \"prompt\": \"What ia the population of India ?\" }";
//
//            // Send request
//            try (OutputStream os = conn.getOutputStream()) {
//                byte[] input = jsonInput.getBytes("utf-8");
//                os.write(input, 0, input.length);
//            }
//
//            // Collect response
//            StringBuilder finalResponse = new StringBuilder();
//            try (BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), "utf-8"))) {
//                String line;
//                while ((line = br.readLine()) != null) {
//                    // Each line is JSON with a "response" field
//                    int start = line.indexOf("\"response\":\"");
//                    if (start != -1) {
//                        start += 12; // move after "response":"
//                        int end = line.indexOf("\"", start);
//                        if (end > start) {
//                            finalResponse.append(line, start, end);
//                        }
//                    }
//                }
//            }
//
//            // Print only the final combined text
//            System.out.println("Final Response:\n" + finalResponse.toString());
//
//            conn.disconnect();
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
}

