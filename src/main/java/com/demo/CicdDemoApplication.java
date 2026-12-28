package com.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Instant;
import java.util.Map;

@SpringBootApplication
@RestController
public class CicdDemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(CicdDemoApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        String version = System.getenv().getOrDefault("APP_VERSION", "1.0.0");
        return """
            <!DOCTYPE html>
            <html>
            <head>
                <title>Java CI/CD Pipeline</title>
                <style>
                    body { font-family: Arial, sans-serif; background: #0f172a; color: #f8fafc; display: flex; justify-content: center; align-items: center; height: 100vh; margin: 0; }
                    .card { background: #1e293b; padding: 40px; border-radius: 12px; text-align: center; box-shadow: 0 10px 25px rgba(0,0,0,0.4); }
                    .badge { display: inline-block; background: #22c55e; color: #052e16; padding: 6px 14px; border-radius: 99px; font-weight: bold; margin-bottom: 16px; }
                    code { background: #334155; padding: 4px 8px; border-radius: 6px; color: #38bdf8; }
                </style>
            </head>
            <body>
                <div class="card">
                    <div class="badge">LIVE &bull; v3</div>
                    <h1>Java Spring Boot CI/CD Pipeline</h1>
                    <p>Automatically built by <b>Jenkins</b> &amp; deployed via <b>Docker</b> on AWS EC2.</p>
                    <p>Commit SHA: <code>""" + version + """
                    </code></p>
                    <p style="font-size: 0.85em; color: #94a3b8;">Health endpoint: <a href="/health" style="color:#38bdf8;">/health</a></p>
                </div>
            </body>
            </html>
            """;
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of(
            "status", "UP",
            "version", System.getenv().getOrDefault("APP_VERSION", "1.0.0"),
            "timestamp", Instant.now().toString()
        );
    }
}