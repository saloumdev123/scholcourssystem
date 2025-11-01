package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.ParentDto;
import sen.saloum.Gestion_cours_informatique.services.ParentService;

import java.util.List;

@RestController
@RequestMapping("/api/parents")
public class ParentController {

    private final ParentService service;

    public ParentController(ParentService service) {
        this.service = service;
    }

    @GetMapping
    public List<ParentDto> getAll() { return service.getAll(); }

    @GetMapping("/{id}")
    public ParentDto getById(@PathVariable Long id) { return service.getById(id); }

    @PostMapping
    public ParentDto create(@RequestBody ParentDto dto) { return service.create(dto); }

    @PutMapping("/{id}")
    public ParentDto update(@PathVariable Long id, @RequestBody ParentDto dto) { return service.update(id, dto); }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) { service.delete(id); }
}
