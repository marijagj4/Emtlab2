package mk.ukim.finki.wp.emtlab1.service.domain;

import mk.ukim.finki.wp.emtlab1.model.domain.Book;
import mk.ukim.finki.wp.emtlab1.model.dto.BookFilterDto;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateBookDto;
import mk.ukim.finki.wp.emtlab1.model.projection.BookDetailsProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.BookSummaryProjection;
import mk.ukim.finki.wp.emtlab1.model.projection.PopularAuthorProjection;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface BookService {

    List<Book> findAll();

    Optional<Book> findById(Long id);

    Optional<Book> create(CreateBookDto bookDto);

    Optional<Book> update(Long id, CreateBookDto bookDto);

    void deleteById(Long id);

    Optional<Book> rent(Long id);

    Page<BookSummaryProjection> findAllFiltered(BookFilterDto filter, Pageable pageable);

    Optional<BookDetailsProjection> findDetailsById(Long id);

    Optional<Book> findByIdWithAuthorAndCountry(Long id);

    List<Book> findMostPopularBooks();

    List<PopularAuthorProjection> findMostPopularAuthors();
}