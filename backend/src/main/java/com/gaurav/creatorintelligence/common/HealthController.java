package com.gaurav.creatorintelligence.common;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
@RestController @RequestMapping("/api")
public class HealthController { @GetMapping("/health") public Map<String,String> health(){return Map.of("status","UP","service","creator-intelligence-api");} }
