package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.ProfesseurDto;
import sen.saloum.Gestion_cours_informatique.models.Professeur;

@Mapper(componentModel = "spring")
public interface ProfesseurMapper {
    ProfesseurDto toDto(Professeur professeur);
    Professeur toEntity(ProfesseurDto dto);
}
