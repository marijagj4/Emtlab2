package mk.ukim.finki.wp.emtlab1.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayAuthorDto;
import mk.ukim.finki.wp.emtlab1.model.exception.AuthorNotFoundException;
import mk.ukim.finki.wp.emtlab1.service.domain.AuthorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/authors")
@RequiredArgsConstructor
public class AuthorController {

    private final AuthorService authorService;

    @GetMapping
    public ResponseEntity<List<DisplayAuthorDto>> findAll() {
        return ResponseEntity.ok(
                authorService.findAll().stream()
                        .map(DisplayAuthorDto::from)
                        .collect(Collectors.toList())
        );
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayAuthorDto> findById(@PathVariable Long id) {
        return authorService.findById(id)
                .map(DisplayAuthorDto::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new AuthorNotFoundException(id));
    }

    @PostMapping
    public ResponseEntity<DisplayAuthorDto> save(@RequestBody @Valid CreateAuthorDto authorDto) {
        return authorService.create(authorDto)
                .map(DisplayAuthorDto::from)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.badRequest().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<DisplayAuthorDto> update(@PathVariable Long id,
                                                   @RequestBody @Valid CreateAuthorDto authorDto) {
        return authorService.update(id, authorDto)
                .map(DisplayAuthorDto::from)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new AuthorNotFoundException(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        authorService.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
