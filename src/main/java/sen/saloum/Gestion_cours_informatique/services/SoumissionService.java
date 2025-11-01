package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.SoumissionDto;
import sen.saloum.Gestion_cours_informatique.mappers.SoumissionMapper;
import sen.saloum.Gestion_cours_informatique.models.Soumission;
import sen.saloum.Gestion_cours_informatique.repos.SoumissionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class SoumissionService {
    private final SoumissionRepository repository;
    private final SoumissionMapper mapper;

    public SoumissionService(SoumissionRepository repository, SoumissionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<SoumissionDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public SoumissionDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public SoumissionDto create(SoumissionDto dto) {
        Soumission soumission = mapper.toEntity(dto);
        return mapper.toDto(repository.save(soumission));
    }

    public SoumissionDto update(Long id, SoumissionDto dto) {
        Soumission existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Soumission not found"));
        existing.setNote(dto.getNote());
        existing.setDateSoumission(dto.getDateSoumission());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
