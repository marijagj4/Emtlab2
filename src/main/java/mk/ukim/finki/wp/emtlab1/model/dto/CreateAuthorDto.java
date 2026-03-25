package mk.ukim.finki.wp.emtlab1.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;
import mk.ukim.finki.wp.emtlab1.model.domain.Country;

public record CreateAuthorDto(
        @NotBlank(message = " A Name is required.")
        String name,
        @NotBlank(message = " A Surname is required.")
        String surname,
        @NotNull(message = "A Country is required.")
        Long countryId
) {
        public Author toAuthor(Country country){
                return new Author(name, surname, country);
        }

}
