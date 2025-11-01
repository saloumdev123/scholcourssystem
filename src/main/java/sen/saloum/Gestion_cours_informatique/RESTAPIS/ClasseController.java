package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.ClasseDto;
import sen.saloum.Gestion_cours_informatique.services.ClasseService;

import java.util.List;

@RestController
@RequestMapping("/api/classes")
public class ClasseController {

    private final ClasseService classeService;

    public ClasseController(ClasseService classeService) {
        this.classeService = classeService;
    }

    @GetMapping
    public ResponseEntity<List<ClasseDto>> getAll() {
        return ResponseEntity.ok(classeService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClasseDto> getById(@PathVariable Long id) {
        return ResponseEntity.ok(classeService.getById(id));
    }

    @PostMapping
    public ResponseEntity<ClasseDto> create(@RequestBody ClasseDto dto) {
        return ResponseEntity.ok(classeService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClasseDto> update(@PathVariable Long id, @RequestBody ClasseDto dto) {
        return ResponseEntity.ok(classeService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        classeService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
