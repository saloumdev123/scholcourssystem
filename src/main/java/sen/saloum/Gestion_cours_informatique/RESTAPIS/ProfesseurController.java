package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.ProfesseurDto;
import sen.saloum.Gestion_cours_informatique.services.ProfesseurService;

import java.util.List;

@RestController
@RequestMapping("/api/professeurs")
public class ProfesseurController {


    private final ProfesseurService service;

    public ProfesseurController(ProfesseurService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProfesseurDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ProfesseurDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ProfesseurDto create(@RequestBody ProfesseurDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public ProfesseurDto update(@PathVariable Long id, @RequestBody ProfesseurDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
