package mk.ukim.finki.wp.emtlab1.repository;

import mk.ukim.finki.wp.emtlab1.model.domain.BookDetailsView;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookDetailsViewRepository extends JpaRepository<BookDetailsView, Long> {
    Page<BookDetailsView> findAll(Pageable pageable);
}