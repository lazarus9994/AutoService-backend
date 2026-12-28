package bg.autoservice.mapper;


import bg.autoservice.dto.DtoToReportedIssue;
import bg.autoservice.dto.ReportedIssueToDto;
import bg.autoservice.model.ReportedIssue;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface ReportedIssueMapper {

    @Mapping(source = "uuid", target = "uuid")
    @Mapping(source = "description", target = "description")
    ReportedIssueToDto toDto(ReportedIssue reportedIssue);


//    @Mapping(source = "description", target = "description")
//    ReportedIssue toEntity(DtoToReportedIssue dtoToReportedIssue);
}
