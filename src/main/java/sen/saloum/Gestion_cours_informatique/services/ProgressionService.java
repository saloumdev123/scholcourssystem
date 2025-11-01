package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.ProgressionDto;
import sen.saloum.Gestion_cours_informatique.mappers.ProgressionMapper;
import sen.saloum.Gestion_cours_informatique.models.Progression;
import sen.saloum.Gestion_cours_informatique.repos.ProgressionRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProgressionService {
    private final ProgressionRepository repository;
    private final ProgressionMapper mapper;

    public ProgressionService(ProgressionRepository repository, ProgressionMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ProgressionDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public ProgressionDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public ProgressionDto create(ProgressionDto dto) {
        Progression progression = mapper.toEntity(dto);
        return mapper.toDto(repository.save(progression));
    }

    public ProgressionDto update(Long id, ProgressionDto dto) {
        Progression existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Progression not found"));
        existing.setPourcentage(dto.getPourcentage());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
