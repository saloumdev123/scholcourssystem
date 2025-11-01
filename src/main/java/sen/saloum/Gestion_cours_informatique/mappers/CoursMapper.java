package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import sen.saloum.Gestion_cours_informatique.dto.CoursDTO;
import sen.saloum.Gestion_cours_informatique.models.Cours;

@Mapper(componentModel = "spring")
public interface CoursMapper {

    @Mapping(target = "auteurNomComplet", expression = "java(c.getAuteur().getUtilisateur().getPrenom() + \" \" + c.getAuteur().getUtilisateur().getNom())")
    CoursDTO toDto(Cours c);
    Cours toEntity(CoursDTO dto);
}
