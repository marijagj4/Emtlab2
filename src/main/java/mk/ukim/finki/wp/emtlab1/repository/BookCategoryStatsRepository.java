package mk.ukim.finki.wp.emtlab1.repository;

import mk.ukim.finki.wp.emtlab1.model.domain.BookCategoryStats;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookCategoryStatsRepository extends JpaRepository<BookCategoryStats, String> {
}