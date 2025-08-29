package com.bajaj.divyansh0969.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("divyansh22bce0969/bfhl")
public class BfhlController {

    @PostMapping
    public ResponseEntity<Map<String, Object>> processData(@RequestBody Map<String, Object> payload) {
        Map<String, Object> response = new HashMap<>();

        try {
            List<String> data = (List<String>) payload.get("data");

            List<String> evenNumbers = new ArrayList<>();
            List<String> oddNumbers = new ArrayList<>();
            List<String> alphabets = new ArrayList<>();
            List<String> specialChars = new ArrayList<>();

            int sum = 0;
            StringBuilder concatAlpha = new StringBuilder();

            for (String item : data) {
                if (item.matches("\\d+")) {
                    int num = Integer.parseInt(item);
                    sum += num;
                    if (num % 2 == 0) {
                        evenNumbers.add(item);
                    } else {
                        oddNumbers.add(item);
                    }
                } else if (item.matches("[a-zA-Z]+")) {
                    alphabets.add(item.toUpperCase());
                    concatAlpha.append(item);
                } else {
                    specialChars.add(item);
                }
            }

            String concatStr = buildAlternatingCapsReverse(concatAlpha.toString());

            response.put("is_success", true);
            response.put("user_id", "john_doe_17091999");
            response.put("email", "john@xyz.com");
            response.put("roll_number", "ABCD123");
            response.put("odd_numbers", oddNumbers);
            response.put("even_numbers", evenNumbers);
            response.put("alphabets", alphabets);
            response.put("special_characters", specialChars);
            response.put("sum", String.valueOf(sum));
            response.put("concat_string", concatStr);

            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("is_success", false);
            response.put("message", "Error processing request: " + e.getMessage());
            return ResponseEntity.badRequest().body(response);
        }
    }

    private String buildAlternatingCapsReverse(String input) {
        StringBuilder sb = new StringBuilder();
        String reversed = new StringBuilder(input).reverse().toString();

        for (int i = 0; i < reversed.length(); i++) {
            char c = reversed.charAt(i);
            if (i % 2 == 0) {
                sb.append(Character.toUpperCase(c));
            } else {
                sb.append(Character.toLowerCase(c));
            }
        }
        return sb.toString();
    }
}
