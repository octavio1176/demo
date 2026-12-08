package BancoMaster.Bank.domain.repository;

import BancoMaster.Bank.domain.entity.Transactions;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<Transactions, Long> {

}
