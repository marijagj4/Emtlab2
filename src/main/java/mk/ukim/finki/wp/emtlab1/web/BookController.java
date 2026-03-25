package mk.ukim.finki.wp.emtlab1.web;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.ActivityLog;
import mk.ukim.finki.wp.emtlab1.model.domain.BookCategoryStats;
import mk.ukim.finki.wp.emtlab1.model.domain.BookDetailsView;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;
import mk.ukim.finki.wp.emtlab1.model.dto.BookFilterDto;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.emtlab1.model.exception.BookNotFoundException;
import mk.ukim.finki.wp.emtlab1.model.projection.BookDetailsProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.BookSummaryProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.PopularAuthorProjection;
import mk.ukim.finki.wp.emtlab1.service.application.BookApplicationService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/books")
@RequiredArgsConstructor
public class BookController {

    private final BookApplicationService bookApplicationService;

    @GetMapping
    public ResponseEntity<List<DisplayBookDto>> findAll() {
        return ResponseEntity.ok(bookApplicationService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DisplayBookDto> findById(@PathVariable Long id) {
        return bookApplicationService.findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayBookDto> save(@RequestBody @Valid CreateBookDto bookDto) {
        return ResponseEntity.ok(bookApplicationService.create(bookDto));
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<DisplayBookDto> update(@PathVariable Long id,
                                                 @RequestBody @Valid CreateBookDto bookDto) {
        return bookApplicationService.update(id, bookDto)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        bookApplicationService.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/rent")
    public ResponseEntity<DisplayBookDto> rent(@PathVariable Long id) {
        return bookApplicationService.rent(id)
                .map(ResponseEntity::ok)
                .orElseThrow(() -> new BookNotFoundException(id));
    }

    // 🔥 NEW — POPULAR BOOKS
    @GetMapping("/popular")
    public ResponseEntity<List<DisplayBookDto>> findMostPopularBooks() {
        return ResponseEntity.ok(bookApplicationService.findMostPopularBooks());
    }

    // 🔥 NEW — POPULAR AUTHORS
    @GetMapping("/popular-authors")
    public ResponseEntity<List<PopularAuthorProjection>> findMostPopularAuthors() {
        return ResponseEntity.ok(bookApplicationService.findMostPopularAuthors());
    }

    @GetMapping("/paged")
    public ResponseEntity<Page<BookSummaryProjection>> findAllFiltered(
            @RequestParam(required = false) BookCategory category,
            @RequestParam(required = false) BookState state,
            @RequestParam(required = false) Long authorId,
            @RequestParam(defaultValue = "false") boolean availableOnly,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String sortDir
    ) {
        Sort sort = sortDir.equalsIgnoreCase("desc")
                ? Sort.by(sortBy).descending()
                : Sort.by(sortBy).ascending();
        Pageable pageable = PageRequest.of(page, size, sort);
        BookFilterDto filter = new BookFilterDto(category, state, authorId, availableOnly);
        return ResponseEntity.ok(bookApplicationService.findAllFiltered(filter, pageable));
    }

    @GetMapping("/{id}/details")
    public ResponseEntity<BookDetailsProjection> findDetailsById(@PathVariable Long id) {
        return bookApplicationService.findDetailsById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/{id}/full")
    public ResponseEntity<DisplayBookDto> findByIdWithAuthorAndCountry(@PathVariable Long id) {
        return bookApplicationService.findByIdWithAuthorAndCountry(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/view")
    public ResponseEntity<Page<BookDetailsView>> findAllFromView(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(bookApplicationService.findAllFromView(pageable));
    }

    @GetMapping("/stats")
    public ResponseEntity<List<BookCategoryStats>> getCategoryStats() {
        return ResponseEntity.ok(bookApplicationService.findCategoryStats());
    }

    @GetMapping("/activity")
    public ResponseEntity<Page<ActivityLog>> getActivityLog(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable pageable = PageRequest.of(page, size);
        return ResponseEntity.ok(bookApplicationService.findActivityLog(pageable));
    }
}