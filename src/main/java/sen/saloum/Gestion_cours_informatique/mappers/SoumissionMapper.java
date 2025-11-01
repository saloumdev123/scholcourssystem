package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.SoumissionDto;
import sen.saloum.Gestion_cours_informatique.models.Soumission;

@Mapper(componentModel = "spring")
public interface SoumissionMapper {
    SoumissionDto toDto(Soumission soumission);
    Soumission toEntity(SoumissionDto dto);
}
