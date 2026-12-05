package BancoMaster.Bank.dto.UserDto;

import BancoMaster.Bank.domain.entity.UserStatus;
import com.fasterxml.jackson.annotation.JsonFormat;

import java.time.LocalDateTime;

public record UserResponse(
        String name,
        UserStatus userStatus,
        @JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "dd/MM/yyyy HH:mm")
        LocalDateTime CreationDate
) {
}
