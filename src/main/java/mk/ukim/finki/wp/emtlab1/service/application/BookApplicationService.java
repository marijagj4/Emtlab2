package mk.ukim.finki.wp.emtlab1.service.application;

import mk.ukim.finki.wp.emtlab1.model.domain.ActivityLog;
import mk.ukim.finki.wp.emtlab1.model.domain.BookCategoryStats;
import mk.ukim.finki.wp.emtlab1.model.domain.BookDetailsView;
import mk.ukim.finki.wp.emtlab1.model.dto.BookFilterDto;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayBookDto;
import mk.ukim.finki.wp.emtlab1.model.projection.BookDetailsProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.BookSummaryProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.PopularAuthorProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BookApplicationService {
    Optional<DisplayBookDto> findById(Long id);
    List<DisplayBookDto> findAll();
    DisplayBookDto create(CreateBookDto createBookDto);
    Optional<DisplayBookDto> update(Long id, CreateBookDto createBookDto);
    Optional<DisplayBookDto> deleteById(Long id);
    Optional<DisplayBookDto> rent(Long id);
    Page<BookSummaryProjection> findAllFiltered(BookFilterDto filter, Pageable pageable);
    Optional<BookDetailsProjection> findDetailsById(Long id);
    Optional<DisplayBookDto> findByIdWithAuthorAndCountry(Long id);
    Page<BookDetailsView> findAllFromView(Pageable pageable);
    List<BookCategoryStats> findCategoryStats();
    Page<ActivityLog> findActivityLog(Pageable pageable);

    List<DisplayBookDto> findMostPopularBooks();
    List<PopularAuthorProjection> findMostPopularAuthors();
}