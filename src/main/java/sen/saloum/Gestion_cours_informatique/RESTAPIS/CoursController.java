package sen.saloum.Gestion_cours_informatique.RESTAPIS;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import sen.saloum.Gestion_cours_informatique.dto.CoursDTO;
import sen.saloum.Gestion_cours_informatique.services.CoursService;

import java.util.List;

@RestController
@RequestMapping("/api/cours")
public class CoursController {

    private final CoursService coursService;

    public CoursController(CoursService coursService) {
        this.coursService = coursService;
    }

    @GetMapping
    public ResponseEntity<List<CoursDTO>> getAll() {
        return ResponseEntity.ok(coursService.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<CoursDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(coursService.getById(id));
    }

    @PostMapping
    public ResponseEntity<CoursDTO> create(@RequestBody CoursDTO dto) {
        return ResponseEntity.ok(coursService.create(dto));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CoursDTO> update(@PathVariable Long id, @RequestBody CoursDTO dto) {
        return ResponseEntity.ok(coursService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        coursService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
