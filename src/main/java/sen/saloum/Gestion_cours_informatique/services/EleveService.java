package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.EleveDto;
import sen.saloum.Gestion_cours_informatique.mappers.EleveMapper;
import sen.saloum.Gestion_cours_informatique.models.Eleve;
import sen.saloum.Gestion_cours_informatique.repos.EleveRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EleveService {

    private final EleveRepository repository;
    private final EleveMapper mapper;

    public EleveService(EleveRepository repository, EleveMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<EleveDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public EleveDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public EleveDto create(EleveDto dto) {
        Eleve eleve = mapper.toEntity(dto);
        return mapper.toDto(repository.save(eleve));
    }

    public EleveDto update(Long id, EleveDto dto) {
        Eleve existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Élève not found"));
        existing.setNom(dto.getNom());
        existing.setPrenom(dto.getPrenom());
        existing.setMatricule(dto.getMatricule());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
