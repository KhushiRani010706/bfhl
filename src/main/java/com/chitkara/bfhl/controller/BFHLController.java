package com.chitkara.bfhl.controller;

import org.springframework.beans.factory.annotation.Value;
import com.chitkara.bfhl.service.GeminiService;
import com.chitkara.bfhl.dto.ResponseDTO;
import com.chitkara.bfhl.service.BFHLService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class BFHLController {

    private final BFHLService service;
    private final GeminiService geminiService;

    public BFHLController(BFHLService service, GeminiService geminiService) {
        this.service = service;
        this.geminiService = geminiService;
    }

    @Value("${official.email}")
    private String EMAIL;

    @PostMapping("/bfhl")
    public ResponseEntity<?> process(@RequestBody Map<String, Object> body) {

        try {

            if (body.size() != 1) {
                return ResponseEntity.badRequest()
                        .body(new ResponseDTO(false, EMAIL, "Send exactly one key"));
            }

            String key = body.keySet().iterator().next();
            Object value = body.get(key);
            Object result;

            switch (key) {

                case "fibonacci":
                    int n = ((Number) value).intValue();
                    result = service.fibonacci(n);
                    break;

                case "prime":
                    List<Integer> primeList = ((List<?>) value)
                            .stream()
                            .map(v -> ((Number) v).intValue())
                            .toList();
                    result = service.getPrimes(primeList);
                    break;

                case "hcf":
                    List<Integer> hcfList = ((List<?>) value)
                            .stream()
                            .map(v -> ((Number) v).intValue())
                            .toList();
                    result = service.hcf(hcfList);
                    break;

                case "lcm":
                    List<Integer> lcmList = ((List<?>) value)
                            .stream()
                            .map(v -> ((Number) v).intValue())
                            .toList();
                    result = service.lcm(lcmList);
                    break;

                case "AI":
                    result = geminiService.askAI(value.toString());
                    break;

                default:
                    return ResponseEntity.badRequest()
                            .body(new ResponseDTO(false, EMAIL, "Invalid key"));
            }

            return ResponseEntity.ok(
                    new ResponseDTO(true, EMAIL, result)
            );

        } catch (Exception e) {
            return ResponseEntity.internalServerError()
                    .body(new ResponseDTO(false, EMAIL, "Server Error"));
        }
    }

    @GetMapping("/health")
    public ResponseEntity<?> health() {
        return ResponseEntity.ok(
                new ResponseDTO(true, EMAIL, null)
        );
    }
}
