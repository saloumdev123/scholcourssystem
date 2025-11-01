package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.ProgressionDto;
import sen.saloum.Gestion_cours_informatique.services.ProgressionService;

import java.util.List;

@RestController
@RequestMapping("/api/progressions")
public class ProgressionController {

    private final ProgressionService service;

    public ProgressionController(ProgressionService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProgressionDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ProgressionDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ProgressionDto create(@RequestBody ProgressionDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public ProgressionDto update(@PathVariable Long id, @RequestBody ProgressionDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
