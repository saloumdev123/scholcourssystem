package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.CoursDTO;
import sen.saloum.Gestion_cours_informatique.mappers.CoursMapper;
import sen.saloum.Gestion_cours_informatique.models.Cours;
import sen.saloum.Gestion_cours_informatique.repos.CoursRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CoursService {

    private final CoursRepository coursRepository;
    private final CoursMapper coursMapper;

    public CoursService(CoursRepository coursRepository, CoursMapper coursMapper) {
        this.coursRepository = coursRepository;
        this.coursMapper = coursMapper;
    }

    public List<CoursDTO> getAll() {
        return coursRepository.findAll()
                .stream()
                .map(coursMapper::toDto)
                .collect(Collectors.toList());
    }

    public CoursDTO getById(Long id) {
        return coursRepository.findById(id)
                .map(coursMapper::toDto)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
    }

    public CoursDTO create(CoursDTO dto) {
        Cours cours = coursMapper.toEntity(dto);
        return coursMapper.toDto(coursRepository.save(cours));
    }

    public CoursDTO update(Long id, CoursDTO dto) {
        Cours existing = coursRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cours non trouvé"));
        existing.setTitre(dto.getTitre());
        existing.setDescription(dto.getDescription());
        existing.setNiveau(dto.getNiveau());
        existing.setMatiere(dto.getMatiere());
        existing.setType(dto.getType());
        existing.setFichierUrl(dto.getFichierUrl());
        return coursMapper.toDto(coursRepository.save(existing));
    }

    public void delete(Long id) {
        coursRepository.deleteById(id);
    }
}
