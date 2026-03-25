package mk.ukim.finki.wp.emtlab1.model.dto;
import mk.ukim.finki.wp.emtlab1.model.domain.Author;

import java.util.List;

public record DisplayAuthorDto(
        Long id,
        String name,
        String surname,
        DisplayCountryDto country
) {
    public static DisplayAuthorDto from(Author author){
        return new DisplayAuthorDto(
                author.getId(),
                author.getName(),
                author.getSurname(),
                DisplayCountryDto.from(author.getCountry())
        );
    };

    public static List<DisplayAuthorDto> from(List<Author> authors) {
        return authors
                .stream()
                .map(DisplayAuthorDto::from)
                .toList();
    }
}

