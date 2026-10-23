package BancoMaster.Bank.dto.AccountRequest;


import jakarta.validation.constraints.Pattern;

public record FindAccountByName (
        @Pattern(regexp = "^[A-Z]+$", message = "So sao permtidas letras maiusculas")
        String name

) {
}
