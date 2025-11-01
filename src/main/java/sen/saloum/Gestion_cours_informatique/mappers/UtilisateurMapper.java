package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.UtilisateurDto;
import sen.saloum.Gestion_cours_informatique.models.Utilisateur;

@Mapper(componentModel = "spring")
public interface UtilisateurMapper {
    UtilisateurDto toDto(Utilisateur utilisateur);
    Utilisateur toEntity(UtilisateurDto dto);
}
