package BancoMaster.Bank.domain.factory;

import BancoMaster.Bank.domain.entity.Account;
import BancoMaster.Bank.domain.entity.Transactions;
import BancoMaster.Bank.domain.repository.AccountRepository;
import BancoMaster.Bank.dto.depositdto.DepositRequestDTO;
import BancoMaster.Bank.exception.AccountException.AccountNotFoundException;
import org.springframework.stereotype.Component;

@Component
public class TransactionFactory {
    private  final  AccountRepository accountRepository;

    public TransactionFactory(AccountRepository accountRepository) {
        this.accountRepository = accountRepository;
    }

    public Transactions deposit(DepositRequestDTO request){
        Account account =accountRepository.findByAccountNumber(request.accountNumber()).orElseThrow(AccountNotFoundException::new);

        return Transactions.builder()
                .amount(request.amount())
                .paymentMethod(request.paymentMethod())
                .currency(request.currency())
                .accountId(String.valueOf(account.getId()))
                .build();
    }
}
