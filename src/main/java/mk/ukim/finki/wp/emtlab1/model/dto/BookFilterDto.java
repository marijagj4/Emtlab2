package mk.ukim.finki.wp.emtlab1.model.dto;

import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookCategory;
import mk.ukim.finki.wp.emtlab1.model.domain.enums.BookState;

public record BookFilterDto(
        BookCategory category,
        BookState state,
        Long authorId,
        boolean availableOnly
) {}