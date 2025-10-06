package com.sampleCRUD.crudArtifact;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class GreetingController {

	@GetMapping("/greet")
	public Map<String, String> greet(@RequestParam(name = "name", required = false, defaultValue = "world") String name) {
		return Map.of("message", "Hello, " + name);
	}
}


