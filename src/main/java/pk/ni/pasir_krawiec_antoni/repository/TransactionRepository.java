package pk.ni.pasir_krawiec_antoni.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pk.ni.pasir_krawiec_antoni.model.Transaction;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
}