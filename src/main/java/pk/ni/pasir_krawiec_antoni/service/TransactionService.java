package pk.ni.pasir_krawiec_antoni.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import pk.ni.pasir_krawiec_antoni.model.Transaction;
import pk.ni.pasir_krawiec_antoni.model.TransactionType;
import pk.ni.pasir_krawiec_antoni.dto.TransactionDTO;
import pk.ni.pasir_krawiec_antoni.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class TransactionService {

    private final TransactionRepository transactionRepository;

    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    public Transaction getTransactionById(Long id) {
        return transactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Transakcja o ID " + id + " nie istnieje"));
    }

    public Transaction createTransaction(TransactionDTO dto) {
        Transaction transaction = new Transaction();
        transaction.setAmount(dto.getAmount());
        transaction.setType(TransactionType.valueOf(dto.getType()));
        transaction.setTag(dto.getTag());
        transaction.setNote(dto.getNote());
        transaction.setTimestamp(LocalDateTime.now());
        return transactionRepository.save(transaction);
    }

    public Transaction updateTransaction(Long id, TransactionDTO dto) {
        Transaction transaction = getTransactionById(id);
        transaction.setAmount(dto.getAmount());
        transaction.setType(TransactionType.valueOf(dto.getType()));
        transaction.setTag(dto.getTag());
        transaction.setNote(dto.getNote());
        return transactionRepository.save(transaction);
    }

    public void deleteTransaction(Long id) {
        getTransactionById(id);
        transactionRepository.deleteById(id);
    }
}