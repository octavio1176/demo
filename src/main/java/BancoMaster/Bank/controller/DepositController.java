package BancoMaster.Bank.controller;
import BancoMaster.Bank.dto.depositdto.DepositRequestDTO;
import BancoMaster.Bank.dto.depositdto.DepositResponseDto;
import BancoMaster.Bank.service.PoolService.DepositService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/deposit")
public class DepositController {
    private final DepositService depositService;

    public DepositController(DepositService depositService) {
        this.depositService = depositService;
    }

    @PostMapping("deposits")
    @PreAuthorize("hasAuthority('ROLE_USER')")
    public ResponseEntity<DepositResponseDto> deposit( @Valid @RequestBody DepositRequestDTO depositRequestDTO){
        System.out.println(depositRequestDTO.accountNumber());
        return ResponseEntity.status(HttpStatus.OK).body(depositService.deposit(depositRequestDTO));

    }
}
