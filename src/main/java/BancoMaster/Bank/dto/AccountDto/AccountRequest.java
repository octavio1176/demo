package BancoMaster.Bank.dto.AccountDto;
import jakarta.validation.constraints.Pattern;

public record AccountRequest(
        @Pattern(
                regexp = "^[A-Z][a-z]+( [A-Z][a-z]+)*$",
                message = "O nome deve conter apenas letras maiusculas e sem caracteres especiais"
        )
        String name
) {

}
