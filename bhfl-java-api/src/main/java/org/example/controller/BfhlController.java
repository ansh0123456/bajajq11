package org.example.Controller;

import org.example.model.ApiResponse;
import org.example.service.*;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class BfhlController {

    @Value("${official.email}")
    private String email;

    @Value("${gemini.api.key:}")
    private String apiKey;

    /* ---------- HEALTH API (STRICT) ---------- */
    @GetMapping("/health")
    public ResponseEntity<Map<String, Object>> health() {
        Map<String, Object> response = new HashMap<>();
        response.put("is_success", true);
        response.put("official_email", email);
        return ResponseEntity.ok(response);
    }

    /* ---------- BFHL API ---------- */
    @PostMapping("/bfhl")
    public ResponseEntity<ApiResponse> bfhl(@RequestBody Map<String, Object> body) {

        if (body == null || body.size() != 1) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, email, null));
        }

        try {
            String key = body.keySet().iterator().next();
            Object value = body.get(key);
            Object result;

            switch (key) {
                case "fibonacci":
                    if (!(value instanceof Number)) // Allow Integer or Long
                        throw new IllegalArgumentException();
                    result = MathService.fibonacci(((Number) value).intValue());
                    break;

                case "prime":
                    if (!(value instanceof List))
                        throw new IllegalArgumentException();
                    result = MathService.primes((List<Integer>) value);
                    break;

                case "lcm":
                    if (!(value instanceof List))
                        throw new IllegalArgumentException();
                    result = MathService.lcm((List<Integer>) value);
                    break;

                case "hcf":
                    if (!(value instanceof List))
                        throw new IllegalArgumentException();
                    result = MathService.hcf((List<Integer>) value);
                    break;

                case "AI":
                    if (!(value instanceof String))
                        throw new IllegalArgumentException();

                    if (apiKey == null || apiKey.isBlank()) {
                        return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE)
                                .body(new ApiResponse(false, email, null));
                    }

                    result = AIService.askAI(value.toString(), apiKey);
                    break;

                default:
                    return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                            .body(new ApiResponse(false, email, null));
            }

            return ResponseEntity.ok(
                    new ApiResponse(true, email, result));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse(false, email, null));
        }
    }
}
