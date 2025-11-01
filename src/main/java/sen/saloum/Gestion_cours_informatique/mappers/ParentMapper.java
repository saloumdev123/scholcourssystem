package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.*;
import sen.saloum.Gestion_cours_informatique.dto.ParentDto;
import sen.saloum.Gestion_cours_informatique.models.Parent;

@Mapper(componentModel = "spring")
public interface ParentMapper {
    ParentDto toDto(Parent parent);
    Parent toEntity(ParentDto dto);
}
