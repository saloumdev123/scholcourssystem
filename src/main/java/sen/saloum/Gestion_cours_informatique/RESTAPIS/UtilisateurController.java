package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.UtilisateurDto;
import sen.saloum.Gestion_cours_informatique.services.UtilisateurService;

import java.util.List;

@RestController
@RequestMapping("/api/utilisateurs")
public class UtilisateurController {

    private final UtilisateurService service;

    public UtilisateurController(UtilisateurService service) {
        this.service = service;
    }

    @GetMapping
    public List<UtilisateurDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public UtilisateurDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public UtilisateurDto create(@RequestBody UtilisateurDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public UtilisateurDto update(@PathVariable Long id, @RequestBody UtilisateurDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
