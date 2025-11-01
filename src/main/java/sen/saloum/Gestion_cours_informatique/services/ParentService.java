package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.ParentDto;
import sen.saloum.Gestion_cours_informatique.mappers.ParentMapper;
import sen.saloum.Gestion_cours_informatique.models.Parent;
import sen.saloum.Gestion_cours_informatique.repos.ParentRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ParentService {
    private final ParentRepository repository;
    private final ParentMapper mapper;

    public ParentService(ParentRepository repository, ParentMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<ParentDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public ParentDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public ParentDto create(ParentDto dto) {
        Parent parent = mapper.toEntity(dto);
        return mapper.toDto(repository.save(parent));
    }

    public ParentDto update(Long id, ParentDto dto) {
        Parent existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Parent not found"));
        existing.setTelephone(dto.getTelephone());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
