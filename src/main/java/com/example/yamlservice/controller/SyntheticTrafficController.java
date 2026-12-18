package com.example.yamlservice.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/health")
public class SyntheticTrafficController {

    @GetMapping("/traffic")
    public ResponseEntity<Map<String, String>> syntheticTraffic() {
        return ResponseEntity.ok(Map.of("status", "UP"));
    }
}
