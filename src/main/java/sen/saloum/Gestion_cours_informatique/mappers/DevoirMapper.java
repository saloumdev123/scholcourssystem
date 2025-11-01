package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.DevoirDto;
import sen.saloum.Gestion_cours_informatique.models.Devoir;

@Mapper(componentModel = "spring")
public interface DevoirMapper {
    DevoirDto toDto(Devoir devoir);
    Devoir toEntity(DevoirDto dto);
}
