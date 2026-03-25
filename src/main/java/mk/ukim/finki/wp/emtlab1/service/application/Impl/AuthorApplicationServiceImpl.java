package mk.ukim.finki.wp.emtlab1.service.application.Impl;


import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.domain.Country;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateAuthorDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayAuthorDto;
import mk.ukim.finki.wp.emtlab1.model.exception.CountryNotFoundException;
import mk.ukim.finki.wp.emtlab1.service.application.AuthorApplicationService;
import mk.ukim.finki.wp.emtlab1.service.domain.AuthorService;
import mk.ukim.finki.wp.emtlab1.service.domain.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthorApplicationServiceImpl implements AuthorApplicationService {

    private final AuthorService authorService;
    private final CountryService countryService;

    @Override
    public Optional<DisplayAuthorDto> findById(Long id) {
        return this.authorService
                .findById(id)
                .map(DisplayAuthorDto::from);
    }

    @Override
    public List<DisplayAuthorDto> findAll() {
        return DisplayAuthorDto.from(this.authorService.findAll());
    }

    @Override
    public DisplayAuthorDto create(CreateAuthorDto createAuthorDto) {

        Country country = this.countryService
                .findById(createAuthorDto.countryId())
                .orElseThrow(() -> new CountryNotFoundException(createAuthorDto.countryId()));

        return this.authorService
                .create(createAuthorDto)
                .map(DisplayAuthorDto::from)
                .orElseThrow();
    }

    @Override
    public Optional<DisplayAuthorDto> update(Long id, CreateAuthorDto createAuthorDto) {
        Country country = this.countryService.findById(createAuthorDto.countryId()).orElseThrow(()->new CountryNotFoundException(createAuthorDto.countryId()));
        return this.authorService
                .update(id, createAuthorDto)
                .map(DisplayAuthorDto::from);
    }

    @Override
    public Optional<DisplayAuthorDto> deleteById(Long id) {
        Optional<Author> author = this.authorService.findById(id);
        this.authorService.deleteById(id);
        return author.map(DisplayAuthorDto::from);
    }
}
