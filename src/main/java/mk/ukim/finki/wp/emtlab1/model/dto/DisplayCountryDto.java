package mk.ukim.finki.wp.emtlab1.model.dto;
import mk.ukim.finki.wp.emtlab1.model.domain.Country;

import java.util.List;

public record DisplayCountryDto(
        Long id,
        String name,
        String continent
) {
    public static DisplayCountryDto from(Country country){
        return new DisplayCountryDto(
                country.getId(),
                country.getName(),
                country.getContinent()
        );
    }

    public static List<DisplayCountryDto> from(List<Country> countires){
        return countires
                .stream()
                .map(DisplayCountryDto::from)
                .toList();
    }
}
