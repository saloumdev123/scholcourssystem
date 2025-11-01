package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.DevoirDto;
import sen.saloum.Gestion_cours_informatique.mappers.DevoirMapper;
import sen.saloum.Gestion_cours_informatique.models.Devoir;
import sen.saloum.Gestion_cours_informatique.repos.DevoirRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class DevoirService {
    private final DevoirRepository repository;
    private final DevoirMapper mapper;

    public DevoirService(DevoirRepository repository, DevoirMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<DevoirDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public DevoirDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public DevoirDto create(DevoirDto dto) {
        Devoir devoir = mapper.toEntity(dto);
        return mapper.toDto(repository.save(devoir));
    }

    public DevoirDto update(Long id, DevoirDto dto) {
        Devoir existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Devoir not found"));
        existing.setTitre(dto.getTitre());
        existing.setDateLimite(dto.getDateLimite());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
