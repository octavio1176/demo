package BancoMaster.Bank.dto.depositdto;

import BancoMaster.Bank.domain.entity.Currency;
import BancoMaster.Bank.domain.entity.PaymentMethod;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotNull;
import lombok.NonNull;

import java.math.BigDecimal;

public record DepositRequestDTO(
        @NonNull
        Long accountNumber,
        @NotNull(message = "O valor do depósito é obrigatório")
        @DecimalMin (message = "O valor deve ser maior que zero", value = "10")
        BigDecimal amount,

        @NotNull(message = "A moeda é obrigatória")
        Currency currency,

        @NotNull(message = "O método de pagamento é obrigatório")
        PaymentMethod paymentMethod
) {}

