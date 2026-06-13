package pk.ni.pasir_krawiec_antoni.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TestController {

    @GetMapping("/api/test")
    public String test() {
        return "Hello, World!";
    }

    @GetMapping("/api/info")
    public java.util.Map<String, String> info() {
        java.util.Map<String, String> map = new java.util.HashMap<>();
        map.put("appName", "Aplikacja Budżetowa");
        map.put("version", "1.0");
        map.put("message", "Witaj w aplikacji budżetowej stworzonej ze Spring Boot!");
        return map;
    }
}