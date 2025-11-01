package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.SoumissionDto;
import sen.saloum.Gestion_cours_informatique.services.SoumissionService;

import java.util.List;

@RestController
@RequestMapping("/api/soumissions")
public class SoumissionController {

    private final SoumissionService service;

    public SoumissionController(SoumissionService service) {
        this.service = service;
    }

    @GetMapping
    public List<SoumissionDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public SoumissionDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public SoumissionDto create(@RequestBody SoumissionDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public SoumissionDto update(@PathVariable Long id, @RequestBody SoumissionDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
