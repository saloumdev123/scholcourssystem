package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.EleveDto;
import sen.saloum.Gestion_cours_informatique.services.EleveService;

import java.util.List;

@RestController
@RequestMapping("/api/eleves")
public class EleveController {

    private final EleveService service;

    public EleveController(EleveService service) {
        this.service = service;
    }

    @GetMapping
    public List<EleveDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public EleveDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public EleveDto create(@RequestBody EleveDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public EleveDto update(@PathVariable Long id, @RequestBody EleveDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
