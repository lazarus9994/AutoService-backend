package bg.autoservice.mapper;


import bg.autoservice.dto.ConditionNoteToDto;
import bg.autoservice.dto.DtoToConditionNote;
import bg.autoservice.model.ConditionNote;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ConditionNoteMapper {


    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "description", target = "description")
    @Mapping(source = "conditionNoteStage", target = "conditionNoteStage")
    ConditionNoteToDto toDto(ConditionNote conditionNote);

    //ConditionNote toEntity(DtoToConditionNote dtoToConditionNote);
}
