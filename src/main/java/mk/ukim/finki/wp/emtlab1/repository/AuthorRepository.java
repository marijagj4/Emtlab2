package mk.ukim.finki.wp.emtlab1.repository;

import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.projection.PopularAuthorProjection;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface AuthorRepository extends JpaRepository<Author, Long> {

    @Query("""
        select a.id as id,
               a.name as name,
               a.surname as surname,
               coalesce(sum(b.rentCount), 0) as totalRents
        from Author a
        left join Book b on b.author.id = a.id
        group by a.id, a.name, a.surname
        order by coalesce(sum(b.rentCount), 0) desc
    """)
    List<PopularAuthorProjection> findMostPopularAuthors();
}