package mk.ukim.finki.wp.emtlab1.service.application.Impl;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.ActivityLog;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.domain.BookCategoryStats;
import mk.ukim.finki.wp.emtlab1.model.domain.BookDetailsView;
import mk.ukim.finki.wp.emtlab1.model.dto.BookFilterDto;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.emtlab1.model.exception.AuthorNotFoundException;
import mk.ukim.finki.wp.emtlab1.model.projection.BookDetailsProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.BookSummaryProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.PopularAuthorProjection;
import mk.ukim.finki.wp.emtlab1.repository.ActivityLogRepository;
import mk.ukim.finki.wp.emtlab1.repository.BookCategoryStatsRepository;
import mk.ukim.finki.wp.emtlab1.repository.BookDetailsViewRepository;
import mk.ukim.finki.wp.emtlab1.service.application.BookApplicationService;
import mk.ukim.finki.wp.emtlab1.service.domain.AuthorService;
import mk.ukim.finki.wp.emtlab1.service.domain.BookService;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class BookApplicationServiceImpl implements BookApplicationService {

    private final BookService bookService;
    private final AuthorService authorService;
    private final BookDetailsViewRepository bookDetailsViewRepository;
    private final BookCategoryStatsRepository bookCategoryStatsRepository;
    private final ActivityLogRepository activityLogRepository;

    @Override
    public Optional<DisplayBookDto> findById(Long id) {
        return this.bookService.findById(id).map(DisplayBookDto::from);
    }

    @Override
    public List<DisplayBookDto> findAll() {
        return DisplayBookDto.from(this.bookService.findAll());
    }

    @Override
    public DisplayBookDto create(CreateBookDto createBookDto) {
        Author author = this.authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));
        return this.bookService.create(createBookDto).map(DisplayBookDto::from).orElseThrow();
    }

    @Override
    public Optional<DisplayBookDto> update(Long id, CreateBookDto createBookDto) {
        Author author = this.authorService.findById(createBookDto.authorId())
                .orElseThrow(() -> new AuthorNotFoundException(createBookDto.authorId()));
        return this.bookService.update(id, createBookDto).map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> deleteById(Long id) {
        Optional<Book> book = this.bookService.findById(id);
        this.bookService.deleteById(id);
        return book.map(DisplayBookDto::from);
    }

    @Override
    public Optional<DisplayBookDto> rent(Long id) {
        return this.bookService.rent(id).map(DisplayBookDto::from);
    }

    @Override
    public Page<BookSummaryProjection> findAllFiltered(BookFilterDto filter, Pageable pageable) {
        return this.bookService.findAllFiltered(filter, pageable);
    }

    @Override
    public Optional<BookDetailsProjection> findDetailsById(Long id) {
        return this.bookService.findDetailsById(id);
    }

    @Override
    public Optional<DisplayBookDto> findByIdWithAuthorAndCountry(Long id) {
        return this.bookService.findByIdWithAuthorAndCountry(id).map(DisplayBookDto::from);
    }

    @Override
    public Page<BookDetailsView> findAllFromView(Pageable pageable) {
        return this.bookDetailsViewRepository.findAll(pageable);
    }

    @Override
    public List<BookCategoryStats> findCategoryStats() {
        return this.bookCategoryStatsRepository.findAll();
    }
    @Override
    public List<DisplayBookDto> findMostPopularBooks() {
        return bookService.findMostPopularBooks()
                .stream()
                .map(DisplayBookDto::from)
                .toList();
    }

    @Override
    public List<PopularAuthorProjection> findMostPopularAuthors() {
        return bookService.findMostPopularAuthors();
    }

    @Override
    public Page<ActivityLog> findActivityLog(Pageable pageable) {
        return this.activityLogRepository.findAll(pageable);
    }
}