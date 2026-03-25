package mk.ukim.finki.wp.emtlab1.web;

import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import mk.ukim.finki.wp.emtlab1.model.dto.CreateCountryDto;
import mk.ukim.finki.wp.emtlab1.model.dto.DisplayCountryDto;
import mk.ukim.finki.wp.emtlab1.model.exception.BookNotFoundException;
import mk.ukim.finki.wp.emtlab1.model.exception.CountryNotFoundException;
import mk.ukim.finki.wp.emtlab1.service.application.CountryApplicationService;
import org.apache.coyote.Response;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/countries")
@AllArgsConstructor
public class CountryController {

    private final CountryApplicationService countryApplicationService;

    @GetMapping("/{id}")
    public ResponseEntity<DisplayCountryDto> findById(@PathVariable Long id){
        return this.countryApplicationService
                .findById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(()-> new CountryNotFoundException(id));
    }

    @GetMapping
    public ResponseEntity<List<DisplayCountryDto>> findAll(){
        return ResponseEntity.ok(this.countryApplicationService.findAll());
    }

    @PostMapping("/add")
    public ResponseEntity<DisplayCountryDto> create(@RequestBody @Valid CreateCountryDto createCountryDto){
        return ResponseEntity.ok(this.countryApplicationService.create(createCountryDto));
    }

    @PutMapping("/{id}/edit")
    public ResponseEntity<DisplayCountryDto> update(@PathVariable Long id, @RequestBody @Valid CreateCountryDto createCountryDto){
        return this.countryApplicationService
                .update(id, createCountryDto)
                .map(ResponseEntity::ok)
                .orElseThrow(()-> new CountryNotFoundException(id));
    }

    @DeleteMapping("/{id}/delete")
    public ResponseEntity<DisplayCountryDto> deleteById(@PathVariable Long id){
        return this.countryApplicationService
                .deleteById(id)
                .map(ResponseEntity::ok)
                .orElseThrow(()-> new CountryNotFoundException(id));
    }


}
