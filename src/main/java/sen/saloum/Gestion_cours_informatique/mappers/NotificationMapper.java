package sen.saloum.Gestion_cours_informatique.mappers;

import org.mapstruct.Mapper;
import sen.saloum.Gestion_cours_informatique.dto.NotificationDTO;
import sen.saloum.Gestion_cours_informatique.models.Notification;

@Mapper(componentModel = "spring")
public interface NotificationMapper {
    NotificationDTO toDto(Notification notification);
    Notification toEntity(NotificationDTO dto);
}
