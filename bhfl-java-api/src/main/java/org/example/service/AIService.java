package org.example.service;

import org.springframework.http.*;
import org.springframework.web.client.RestTemplate;

import java.util.*;

public class AIService {

    public static String askAI(String question, String apiKey) {
        String url = "https://generativelanguage.googleapis.com/v1beta/models/gemini-2.5-flash:generateContent?key="
                + apiKey;

        try {
            Map<String, Object> body = new HashMap<>();
            body.put("contents", List.of(
                    Map.of("parts", List.of(
                            Map.of("text", question + " Answer in one word only. No punctuation.")))));

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_JSON);

            HttpEntity<Map<String, Object>> request = new HttpEntity<>(body, headers);

            RestTemplate restTemplate = new RestTemplate();

            System.out.println("🔹 Calling Gemini API...");
            Map<String, Object> response = restTemplate.postForObject(url, request, Map.class);
            System.out.println("🔹 Gemini RAW response: " + response);

            if (response == null || !response.containsKey("candidates")) {
                return "Unknown";
            }

            List<Map<String, Object>> candidates = (List<Map<String, Object>>) response.get("candidates");
            if (candidates.isEmpty())
                return "Unknown";

            Map<String, Object> content = (Map<String, Object>) candidates.get(0).get("content");
            List<Map<String, Object>> parts = (List<Map<String, Object>>) content.get("parts");
            if (parts.isEmpty())
                return "Unknown";

            String text = parts.get(0).get("text").toString();
            return text.replaceAll("[^a-zA-Z0-9]", ""); // Allow numbers too just in case

        } catch (Exception e) {
            System.out.println("❌ Gemini API failed");
            e.printStackTrace();
            return "Unknown";
        }
    }
}
