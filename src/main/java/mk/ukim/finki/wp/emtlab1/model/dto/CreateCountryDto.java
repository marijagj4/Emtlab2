package mk.ukim.finki.wp.emtlab1.model.dto;


import jakarta.validation.constraints.NotBlank;
import mk.ukim.finki.wp.emtlab1.model.domain.Country;

public record CreateCountryDto(
        @NotBlank(message = "A name is required.")
        String name,
        String continent
) {
    public Country toCountry(){
        return new Country(name, continent);
    }
}
