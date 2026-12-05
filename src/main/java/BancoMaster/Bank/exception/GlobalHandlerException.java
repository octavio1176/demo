package BancoMaster.Bank.exception;
import BancoMaster.Bank.exception.AccountException.AccountLimitReachedException;
import BancoMaster.Bank.exception.AccountException.AccountNameAlreadyExistException;
import BancoMaster.Bank.exception.AccountException.AccountNotFoundException;
import BancoMaster.Bank.exception.AccountException.BlankNameException;
import BancoMaster.Bank.exception.UserException.*;
import org.jspecify.annotations.NonNull;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalHandlerException {

    @ExceptionHandler(EmailAlreadyExistException.class)
    public ResponseEntity<RestErrorMessage> email(@NonNull EmailAlreadyExistException e){
    RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.ALREADY_REPORTED, e.getMessage());
    return ResponseEntity.status(HttpStatus.ALREADY_REPORTED).body(errorMessage);
    }

    @ExceptionHandler (CodeExpiredException.class)
    public ResponseEntity<RestErrorMessage>  CodeExpired(@NonNull CodeExpiredException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.BAD_REQUEST, e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    @ExceptionHandler (CodenotFoundException.class)
    public ResponseEntity<RestErrorMessage>  codeNotfound(@NonNull CodenotFoundException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.BAD_REQUEST, e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    @ExceptionHandler (UsernotfoundException.class)
    public ResponseEntity<RestErrorMessage>  userNotFound(@NonNull UsernotfoundException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.NOT_FOUND,  e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
    }

    @ExceptionHandler (AccountNotFoundException.class)
    public ResponseEntity<RestErrorMessage>  AccountNotFound(@NonNull AccountNotFoundException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.NOT_FOUND,  e.getMessage());
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorMessage);
    }

    @ExceptionHandler (AccountLimitReachedException.class)
    public ResponseEntity<RestErrorMessage>  AccountLimitReached(@NonNull AccountLimitReachedException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.BAD_REQUEST,  e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }

    @ExceptionHandler (BlankNameException.class)
    public ResponseEntity<RestErrorMessage>  BlankName(@NonNull BlankNameException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.BAD_REQUEST,  e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }


    @ExceptionHandler (AccountNameAlreadyExistException.class)
    public ResponseEntity<RestErrorMessage>  AccountNameExist(@NonNull AccountNameAlreadyExistException e){
        RestErrorMessage errorMessage = new RestErrorMessage(HttpStatus.BAD_REQUEST,  e.getMessage());
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorMessage);
    }
}


