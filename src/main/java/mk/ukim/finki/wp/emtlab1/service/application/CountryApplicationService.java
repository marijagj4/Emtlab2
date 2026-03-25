package mk.ukim.finki.wp.emtlab1.service.application;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateCountryDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayCountryDto;

import java.util.List;
import java.util.Optional;

public interface CountryApplicationService {
    Optional<DisplayCountryDto> findById(Long id);

    List<DisplayCountryDto> findAll();

    DisplayCountryDto create(CreateCountryDto createCountryDto);

    Optional<DisplayCountryDto> update(Long id, CreateCountryDto createCountryDto);

    Optional<DisplayCountryDto> deleteById(Long id);
}
