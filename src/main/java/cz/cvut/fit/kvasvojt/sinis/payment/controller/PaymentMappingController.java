package cz.cvut.fit.kvasvojt.sinis.payment.controller;

import cz.cvut.fit.kvasvojt.sinis.abstractClasses.business.AbstractDeleteService;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.controller.AbstractDeleteController;
import cz.cvut.fit.kvasvojt.sinis.abstractClasses.dto.RecordableDeleteEntityCreateDto;
import cz.cvut.fit.kvasvojt.sinis.member.business.MemberService;
import cz.cvut.fit.kvasvojt.sinis.member.domain.Member;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentMappingService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.PaymentService;
import cz.cvut.fit.kvasvojt.sinis.payment.business.SemesterService;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentAbstract;
import cz.cvut.fit.kvasvojt.sinis.payment.domain.PaymentMapping;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.PaymentMappingCreateDto;
import cz.cvut.fit.kvasvojt.sinis.payment.dto.PaymentMappingResponseDto;
import org.modelmapper.ModelMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
public class PaymentMappingController extends AbstractDeleteController<PaymentMapping, PaymentMappingResponseDto, PaymentMappingResponseDto> {


    private final PaymentMappingService paymentMappingService;
    private final MemberService memberService;
    private final SemesterService semesterService;
    private final PaymentService paymentService;


    PaymentMappingController(PaymentMappingService paymentMappingService, ModelMapper modelMapper, MemberService memberService, SemesterService semesterService, PaymentService paymentService) {
        super(modelMapper);
        this.paymentMappingService = paymentMappingService;
        this.memberService = memberService;
        this.semesterService = semesterService;
        this.paymentService = paymentService;
    }

    @Override
    @GetMapping("/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public Collection<PaymentMappingResponseDto> getAll(@RequestParam(required = false, defaultValue = "true") boolean isNotDeleted) {
        return super.getAll(isNotDeleted);
    }

    @GetMapping("/members/{idMember}/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountantOrOwner(authentication, #idMember)")
    Iterable<PaymentMappingResponseDto> getAllByMemberId(@PathVariable Long idMember, @RequestParam(required = false, defaultValue = "false") boolean isDeletionRequested) {
        return convertManyToDTO(paymentMappingService.getByMemberId(idMember, isDeletionRequested));
    }

    @PostMapping("/payment-mappings")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMappingResponseDto> create(@Validated @RequestBody PaymentMappingCreateDto paymentMappingCreateDto, @AuthenticationPrincipal Member loginMember) {


        PaymentAbstract payment = this.paymentService.getEntityById(paymentMappingCreateDto.getIdPayment());
        PaymentMapping newAPaymentMapping = paymentMappingService.create(loginMember, paymentMappingCreateDto, payment);

        return new ResponseEntity<>(convertToDto(newAPaymentMapping), HttpStatus.CREATED);
    }


    @Override
    @PatchMapping("/payment-mappings/{idPaymentMapping}")
    @PreAuthorize("@myAuthorization.isAccountant(authentication)")
    public ResponseEntity<PaymentMappingResponseDto> deletion(@Validated @RequestBody RecordableDeleteEntityCreateDto recordableDeleteEntityCreateDto, @PathVariable Long idPaymentMapping, @AuthenticationPrincipal Member loginMember) {
        return super.deletion(recordableDeleteEntityCreateDto, idPaymentMapping, loginMember);
    }

    @Override
    protected AbstractDeleteService<PaymentMapping> getService() {
        return paymentMappingService;
    }


    @Override
    protected Class<PaymentMapping> getEntityClass() {
        return PaymentMapping.class;
    }

    @Override
    protected Class<PaymentMappingResponseDto> getDtoClass() {
        return PaymentMappingResponseDto.class;
    }


}
