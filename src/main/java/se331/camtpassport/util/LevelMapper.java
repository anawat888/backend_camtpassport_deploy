package se331.camtpassport.util;

import java.util.List;
import se331.camtpassport.entity.Level;

import org.mapstruct.Mapper;
import org.mapstruct.factory.Mappers;
import se331.camtpassport.entity.Benefit;
import se331.camtpassport.entity.LevelBenefitDTO;

import se331.camtpassport.entity.LevelDTO;
import se331.camtpassport.entity.ServiceItem;
import se331.camtpassport.entity.LevelServiceItemDTO;

@Mapper 
public interface LevelMapper {
    LevelMapper INSTANCE = Mappers.getMapper(LevelMapper.class);

    LevelDTO getLevelDTO(Level level);
    List<LevelDTO> getLevelDTO(List<Level> levels);
    LevelBenefitDTO getLevelBenefitDTO(Benefit benefit);
    LevelServiceItemDTO getLevelServiceItemDTO(ServiceItem serviceItem);

}
