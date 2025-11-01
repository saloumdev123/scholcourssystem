package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.ProfesseurDto;
import sen.saloum.Gestion_cours_informatique.mappers.ProfesseurMapper;
import sen.saloum.Gestion_cours_informatique.models.Professeur;
import sen.saloum.Gestion_cours_informatique.repos.ProfesseurRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProfesseurService {
    private final ProfesseurRepository repository;
    private final ProfesseurMapper mapper;

    public ProfesseurService(ProfesseurRepository repository, ProfesseurMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProfesseurDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public ProfesseurDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public ProfesseurDto create(ProfesseurDto dto) {
        Professeur professeur = mapper.toEntity(dto);
        return mapper.toDto(repository.save(professeur));
    }

    public ProfesseurDto update(Long id, ProfesseurDto dto) {
        Professeur existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Professeur not found"));
        existing.setMatiere(dto.getMatiere());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
