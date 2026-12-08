package BancoMaster.Bank.dto.depositdto;
import BancoMaster.Bank.domain.entity.Currency;
import BancoMaster.Bank.domain.entity.PaymentMethod;
import com.fasterxml.jackson.annotation.JsonFormat;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record DepositResponseDto(

        String accountName,
        BigDecimal amount,
        Currency currency,
        PaymentMethod paymentMethod,
        BigDecimal newBalance,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm:ss")
        LocalDateTime depositDate
) {


}
