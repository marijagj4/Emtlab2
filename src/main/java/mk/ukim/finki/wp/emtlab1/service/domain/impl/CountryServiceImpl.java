package mk.ukim.finki.wp.emtlab1.service.domain.impl;

import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.domain.Country;
import mk.ukim.finki.wp.emtlab1.repository.CountryRepository;
import mk.ukim.finki.wp.emtlab1.service.domain.CountryService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class CountryServiceImpl implements CountryService {

    private final CountryRepository countryRepository;

    @Override
    public Optional<Country> findById(Long id) {
        return this.countryRepository.findById(id);
    }

    @Override
    public List<Country> findAll() {
        return this.countryRepository.findAll();
    }

    @Override
    public Country create(Country country) {
        return this.countryRepository.save(country);
    }

    @Override
    public Optional<Country> update(Long id, Country country) {
        return this.countryRepository.findById(id)
                .map((existingCountry)->{
                    existingCountry.setName(country.getName());
                    existingCountry.setContinent(country.getContinent());
                    return this.countryRepository.save(existingCountry);
                });
    }

    @Override
    public Optional<Country> deleteById(Long id) {
        Optional<Country> country = this.countryRepository.findById(id);

        country.ifPresent(this.countryRepository::delete);
        return country;
    }
}

