package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.ProgressionDto;
import sen.saloum.Gestion_cours_informatique.models.Progression;

@Mapper(componentModel = "spring")
public interface ProgressionMapper {
    ProgressionDto toDto(Progression progression);
    Progression toEntity(ProgressionDto dto);
}
