package mk.ukim.finki.wp.emtlab1.service.domain;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateAuthorDto;

import java.util.List;
import java.util.Optional;

public interface AuthorService {
    List<Author> findAll();
    Optional<Author> findById(Long id);
    Optional<Author> create(CreateAuthorDto authorDto);
    Optional<Author> update(Long id, CreateAuthorDto authorDto);
    void deleteById(Long id);
}
