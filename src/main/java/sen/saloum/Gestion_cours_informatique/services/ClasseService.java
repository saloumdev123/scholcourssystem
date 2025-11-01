package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.ClasseDto;
import sen.saloum.Gestion_cours_informatique.mappers.ClasseMapper;
import sen.saloum.Gestion_cours_informatique.models.Classe;
import sen.saloum.Gestion_cours_informatique.repos.ClasseRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ClasseService {
    private final ClasseRepository classeRepository;
    private final ClasseMapper classeMapper;

    public ClasseService(ClasseRepository classeRepository, ClasseMapper classeMapper) {
        this.classeRepository = classeRepository;
        this.classeMapper = classeMapper;
    }

    public List<ClasseDto> getAll() {
        return classeRepository.findAll()
                .stream()
                .map(classeMapper::toDto)
                .collect(Collectors.toList());
    }

    public ClasseDto getById(Long id) {
        return classeRepository.findById(id)
                .map(classeMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Classe non trouvée"));
    }

    public ClasseDto create(ClasseDto dto) {
        Classe classe = classeMapper.toEntity(dto);
        return classeMapper.toDto(classeRepository.save(classe));
    }

    public ClasseDto update(Long id, ClasseDto dto) {
        Classe existing = classeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Classe non trouvée"));
        existing.setNom(dto.getNom());
        existing.setNiveau(dto.getNiveau());
        return classeMapper.toDto(classeRepository.save(existing));
    }

    public void delete(Long id) {
        classeRepository.deleteById(id);
    }
}
