package sen.saloum.Gestion_cours_informatique.services;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import sen.saloum.Gestion_cours_informatique.dto.UtilisateurDto;
import sen.saloum.Gestion_cours_informatique.mappers.UtilisateurMapper;
import sen.saloum.Gestion_cours_informatique.models.Utilisateur;
import sen.saloum.Gestion_cours_informatique.repos.UtilisateurRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UtilisateurService {
    private final UtilisateurRepository repository;
    private final UtilisateurMapper mapper;

    public UtilisateurService(UtilisateurRepository repository, UtilisateurMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<UtilisateurDto> getAll() {
        return repository.findAll().stream().map(mapper::toDto).collect(Collectors.toList());
    }

    public UtilisateurDto getById(Long id) {
        return repository.findById(id).map(mapper::toDto).orElse(null);
    }

    public UtilisateurDto create(UtilisateurDto dto) {
        Utilisateur utilisateur = mapper.toEntity(dto);
        return mapper.toDto(repository.save(utilisateur));
    }

    public UtilisateurDto update(Long id, UtilisateurDto dto) {
        Utilisateur existing = repository.findById(id).orElseThrow(() -> new RuntimeException("Utilisateur not found"));
        existing.setNom(dto.getNom());
        existing.setPrenom(dto.getPrenom());
        existing.setEmail(dto.getEmail());
        return mapper.toDto(repository.save(existing));
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}
