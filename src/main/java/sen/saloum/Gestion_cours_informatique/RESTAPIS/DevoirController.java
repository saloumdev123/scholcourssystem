package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.DevoirDto;
import sen.saloum.Gestion_cours_informatique.services.DevoirService;

import java.util.List;

@RestController
@RequestMapping("/api/devoirs")
public class DevoirController {

    private final DevoirService service;

    public DevoirController(DevoirService service) {
        this.service = service;
    }

    @GetMapping
    public List<DevoirDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public DevoirDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public DevoirDto create(@RequestBody DevoirDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public DevoirDto update(@PathVariable Long id, @RequestBody DevoirDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
