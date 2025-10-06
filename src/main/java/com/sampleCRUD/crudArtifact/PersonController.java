package com.sampleCRUD.crudArtifact;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.validation.annotation.Validated;

@RestController
@RequestMapping("/api/people")
public class PersonController {

    private final PersonRepository personRepository;
    private final com.sampleCRUD.crudArtifact.service.PersonService personService;

	@Autowired
    public PersonController(PersonRepository personRepository, com.sampleCRUD.crudArtifact.service.PersonService personService) {
        this.personRepository = personRepository;
        this.personService = personService;
	}

    @GetMapping
    public ResponseEntity<ApiResponse<PagedResponse<com.sampleCRUD.crudArtifact.dto.PersonDto>>> list(
            @org.springframework.web.bind.annotation.RequestParam(name = "page", defaultValue = "0") int page,
            @org.springframework.web.bind.annotation.RequestParam(name = "size", defaultValue = "10") int size) {
        if (page < 0) page = 0;
        if (size <= 0) size = 10;
        List<Person> all = personService.findAll();
        int from = Math.min(page * size, all.size());
        int to = Math.min(from + size, all.size());
        List<Person> slice = all.subList(from, to);
        List<com.sampleCRUD.crudArtifact.dto.PersonDto> items = slice.stream()
                .map(com.sampleCRUD.crudArtifact.mapper.PersonMapper::toDto)
                .toList();
        long total = personService.countAll();
        PagedResponse<com.sampleCRUD.crudArtifact.dto.PersonDto> payload = new PagedResponse<>(items, total);
        return ResponseEntity.ok(new ApiResponse<>(true, "People fetched", payload));
    }

	@GetMapping("/{id}")
	public ResponseEntity<Person> get(@PathVariable String id) {
		return personRepository.findById(id)
			.map(ResponseEntity::ok)
			.orElseGet(() -> ResponseEntity.notFound().build());
	}

    @PostMapping
    public ResponseEntity<ApiResponse<com.sampleCRUD.crudArtifact.dto.PersonDto>> create(@Validated @RequestBody com.sampleCRUD.crudArtifact.dto.PersonDto dto) {
        try {
            Person saved = personService.create(dto);
            com.sampleCRUD.crudArtifact.dto.PersonDto out = com.sampleCRUD.crudArtifact.mapper.PersonMapper.toDto(saved);
            ApiResponse<com.sampleCRUD.crudArtifact.dto.PersonDto> body = new ApiResponse<>(true, "Person created successfully", out);
            return ResponseEntity.status(HttpStatus.CREATED).body(body);
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>(false, ex.getMessage(), null));
        }
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<com.sampleCRUD.crudArtifact.dto.PersonDto>> update(@PathVariable String id, @Validated @RequestBody com.sampleCRUD.crudArtifact.dto.PersonDto dto) {
        try {
            return personService.update(id, dto)
                .map(saved -> {
                    com.sampleCRUD.crudArtifact.dto.PersonDto out = com.sampleCRUD.crudArtifact.mapper.PersonMapper.toDto(saved);
                    return ResponseEntity.ok(new ApiResponse<>(true, "Person updated successfully", out));
                })
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(false, "Person not found", null)));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(new ApiResponse<>(false, ex.getMessage(), null));
        }
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        boolean deleted = personService.delete(id);
        if (!deleted) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ApiResponse<>(false, "Person not found", null));
        }
        return ResponseEntity.status(HttpStatus.NO_CONTENT)
            .body(new ApiResponse<>(true, "Person deleted successfully", null));
    }
}


