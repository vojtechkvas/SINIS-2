package cz.cvut.fit.kvasvojt.sinis.membership.controller;

import com.fasterxml.jackson.databind.JsonMappingException;
import cz.cvut.fit.kvasvojt.sinis.membership.business.SemestrService;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.SemestrGetDto;
import cz.cvut.fit.kvasvojt.sinis.membership.controller.dto.SemestrPostDto;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.membership.domain.Semestr;
import jakarta.validation.Valid;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@RestController
public class SemestrController extends AbstractController<Semestr, SemestrGetDto, SemestrPostDto> {


    private final SemestrService semestrService;

    SemestrController(ModelMapper modelMapper, SemestrService semestrService) {
        super(modelMapper);
        this.semestrService = semestrService;
    }


    @GetMapping("/semestrs")
    List<SemestrGetDto> getAll() {
        System.out.println(semestrService.getAll());
        return convertManyToDTO(semestrService.getAll());
    }


    @PostMapping("/semestrs")
    public ResponseEntity<?> create(@Validated @RequestBody SemestrPostDto semestrPostDto, @AuthenticationPrincipal Member loginMember) {
   /*
        if (semestrPostDto.getStartOfSemestr() .before (semestrPostDto.getEndOfSemestr())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).body("Start of semestr must be lower then end of semestr.");
        }
*/
        Semestr newSemestr = convertToEntity(semestrPostDto, loginMember);

        newSemestr = this.semestrService.create(newSemestr);

        return new ResponseEntity<>(convertToDto(newSemestr), HttpStatus.CREATED);

    }


    @PutMapping("/semestrs/{semestrsId}")

    public ResponseEntity<?> create(@Validated @RequestBody SemestrPostDto semestrPostDto, @PathVariable Long semestrsId, @AuthenticationPrincipal Member loginMember) {

        Optional<Semestr> semestrOptional = this.semestrService.getById(semestrsId);

        if (semestrOptional.isEmpty()) {
            return new ResponseEntity<>("Semestr not found with ID: " + semestrsId, HttpStatus.NOT_FOUND);
        }

        Semestr existingSemestr = semestrOptional.get();
        existingSemestr = updateEntity(semestrPostDto, existingSemestr, loginMember);
        existingSemestr = semestrService.update(existingSemestr);

        return new ResponseEntity<>(convertToDto(existingSemestr), HttpStatus.OK);
    }


    private Semestr updateEntity(SemestrPostDto semestrPostDto, Semestr semestr, Member updatedBy) {
        modelMapper.map(semestrPostDto, semestr);
        semestr = semestrService.update(semestr);
        semestr.setUpdatedAt(new Date());
        semestr.setUpdatedBy(updatedBy);
        return semestr;
    }


    /* */


    protected Semestr convertToEntity(SemestrPostDto semestrPostDto, Member updatedBy) {
        Semestr newSemestr = convertToEntity(semestrPostDto);
        newSemestr.setUpdatedBy(updatedBy);
        return newSemestr;
    }

    @Override
    protected Class<Semestr> getEntityClass() {
        return Semestr.class;
    }

    @Override
    protected Class<SemestrGetDto> getDtoClass() {
        return SemestrGetDto.class;
    }
}
