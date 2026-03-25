package mk.ukim.finki.wp.emtlab1.service.application.Impl;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateCountryDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayCountryDto;
import mk.ukim.finki.wp.emtlab1.service.application.CountryApplicationService;
import mk.ukim.finki.wp.emtlab1.service.domain.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CountryApplicationServiceImpl implements CountryApplicationService {

    private final CountryService countryService;

    @Override
    public Optional<DisplayCountryDto> findById(Long id) {
        return this.countryService.findById(id)
                .map(DisplayCountryDto::from);
    }

    @Override
    public List<DisplayCountryDto> findAll() {
        return DisplayCountryDto.from(this.countryService.findAll());
    }

    @Override
    public DisplayCountryDto create(CreateCountryDto createCountryDto) {
        return DisplayCountryDto.from(this.countryService.create(createCountryDto.toCountry()));
    }

    @Override
    public Optional<DisplayCountryDto> update(Long id, CreateCountryDto createCountryDto) {
        return this.countryService
                .update(id, createCountryDto.toCountry())
                .map(DisplayCountryDto::from);
    }

    @Override
    public Optional<DisplayCountryDto> deleteById(Long id) {
        return this.countryService
                .deleteById(id)
                .map(DisplayCountryDto::from);
    }
}
