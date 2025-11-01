package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.EleveDto;
import sen.saloum.Gestion_cours_informatique.models.Eleve;

@Mapper(componentModel = "spring")
public interface EleveMapper {
    EleveDto toDto(Eleve eleve);
    Eleve toEntity(EleveDto dto);
}
