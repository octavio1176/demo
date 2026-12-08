package BancoMaster.Bank.service.PoolService;
import BancoMaster.Bank.domain.entity.Account;
import BancoMaster.Bank.domain.entity.TransactionType;
import BancoMaster.Bank.domain.entity.Transactions;
import BancoMaster.Bank.domain.factory.TransactionFactory;
import BancoMaster.Bank.domain.repository.AccountRepository;
import BancoMaster.Bank.domain.repository.TransactionRepository;
import BancoMaster.Bank.dto.depositdto.DepositRequestDTO;
import BancoMaster.Bank.dto.depositdto.DepositResponseDto;
import BancoMaster.Bank.exception.AccountException.AccountNotFoundException;
import org.jspecify.annotations.NonNull;
import org.springframework.stereotype.Service;

@Service
public class DepositService {
     private final AccountRepository accountRepository;
     private  final TransactionFactory transactionFactory;
     private final TransactionRepository transactions;


     public DepositService(AccountRepository accountRepository, TransactionFactory transactionFactory, TransactionRepository transactions) {
        this.accountRepository = accountRepository;
        this.transactionFactory = transactionFactory;
        this.transactions= transactions;
     }

     public DepositResponseDto deposit(@NonNull DepositRequestDTO deposit){
        Account account =accountRepository.findByAccountNumber(deposit.accountNumber()).orElseThrow(AccountNotFoundException::new);

        account.setBalance(account.getBalance().add(deposit.amount()));
        accountRepository.save(account);

        Transactions deposit1 = transactionFactory.deposit(deposit);
        deposit1.setTransactionType(TransactionType.DEPOSIT);
        deposit1.depositData();

        transactions.save(deposit1);

       return new DepositResponseDto(account.getName(),deposit.amount(),deposit1.getCurrency(),deposit1.getPaymentMethod(),account.getBalance(),deposit1.getTransactionData());
   }
}
