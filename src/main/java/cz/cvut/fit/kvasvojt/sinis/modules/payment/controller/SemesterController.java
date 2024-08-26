package cz.cvut.fit.kvasvojt.sinis.modules.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstract_classes.controller.AbstractModelMapperController;
import cz.cvut.fit.kvasvojt.sinis.modules.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.domain.Semester;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.SemesterCreateDto;
import cz.cvut.fit.kvasvojt.sinis.modules.payment.dto.SemesterResponseDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@Tag(name = "Payment")
@RestController
public class SemesterController extends AbstractModelMapperController<Semester, SemesterResponseDto, SemesterCreateDto> {


    private final SemesterService semesterService;

    SemesterController(ModelMapper modelMapper, SemesterService semesterService) {
        super(modelMapper);
        this.semesterService = semesterService;
    }

    @Operation(
            summary = "Get all semesters",
            description = "This endpoint return all semesters."
    )
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/semesters")
    public Collection<SemesterResponseDto> getAll() {
        return convertManyToDTO(semesterService.getAll());
    }

    @Operation(
            summary = "Create semester",
            description = "Create semester."
    )
    @ResponseStatus(HttpStatus.CREATED)
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Time conflict detected in mapping payment. Cannot create semester.\"}")))
    @PostMapping("/semesters")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<SemesterResponseDto> create(@Validated @RequestBody SemesterCreateDto semesterCreateDto, @AuthenticationPrincipal Member loginMember) {

        Semester newSemester = convertToEntity(semesterCreateDto, loginMember);

        newSemester = this.semesterService.create(newSemester);

        return new ResponseEntity<>(convertToDto(newSemester), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Update semester",
            description = "Update semester."
    )
    @ApiResponse(responseCode = "404", content = @Content(schema = @Schema(example = "{\"message\": \"Entity with id = 1 not found.\"}")))
    @ApiResponse(responseCode = "409", content = @Content(schema = @Schema(example = "{\"message\":\"Time conflict detected in mapping payment. Cannot create semester.\"}")))
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/semesters/{idSemester}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<SemesterResponseDto> create(@Validated @RequestBody SemesterCreateDto semesterCreateDto,
                                                      @Parameter(description = "The id of the Semester to update", example = "{{idSemester}}") @PathVariable Long idSemester,
                                                      @AuthenticationPrincipal Member loginMember) {

        Semester existingSemester = this.semesterService.getEntityById(idSemester);

        Semester updateSemester = updateEntity(semesterCreateDto, existingSemester, loginMember);

        updateSemester = semesterService.update(updateSemester);

        return new ResponseEntity<>(convertToDto(updateSemester), HttpStatus.OK);
    }


    private Semester updateEntity(SemesterCreateDto semesterCreateDto, Semester semester, Member updatedBy) {
        modelMapper.map(semesterCreateDto, semester);

        semester.setUpdatedBy(updatedBy);
        return semester;
    }


    protected Semester convertToEntity(SemesterCreateDto semesterCreateDto, Member updatedBy) {
        Semester newSemester = convertToEntity(semesterCreateDto);
        newSemester.setUpdatedBy(updatedBy);
        return newSemester;
    }

    @Override
    protected Class<Semester> getEntityClass() {
        return Semester.class;
    }

    @Override
    protected Class<SemesterResponseDto> getDtoClass() {
        return SemesterResponseDto.class;
    }
}
