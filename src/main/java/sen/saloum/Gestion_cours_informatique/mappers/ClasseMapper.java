package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.Mapper;
import sen.saloum.Gestion_cours_informatique.dto.ClasseDto;
import sen.saloum.Gestion_cours_informatique.models.Classe;

@Mapper(componentModel = "spring")
public interface ClasseMapper {
    ClasseDto toDto(Classe entity);
    Classe toEntity(ClasseDto dto);
}
