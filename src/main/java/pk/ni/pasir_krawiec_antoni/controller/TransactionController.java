package pk.ni.pasir_krawiec_antoni.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pk.ni.pasir_krawiec_antoni.model.Transaction;
import pk.ni.pasir_krawiec_antoni.repository.TransactionRepository;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {

    private final TransactionRepository transactionRepository;

    public TransactionController(TransactionRepository transactionRepository) {
        this.transactionRepository = transactionRepository;
    }

    // GET - pobierz wszystkie transakcje
    @GetMapping
    public List<Transaction> getAllTransactions() {
        return transactionRepository.findAll();
    }

    // GET - pobierz transakcję po ID
    @GetMapping("/{id}")
    public ResponseEntity<Transaction> getTransactionById(@PathVariable Long id) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transakcja o ID " + id + " nie istnieje"));
        return ResponseEntity.ok(transaction);
    }

    // POST - dodaj nową transakcję
    @PostMapping
    public Transaction createTransaction(@RequestBody Transaction transaction) {
        return transactionRepository.save(transaction);
    }

    // PUT - edytuj transakcję
    @PutMapping("/{id}")
    public ResponseEntity<Transaction> updateTransaction(@PathVariable Long id, @RequestBody Transaction transactionDetails) {
        Transaction transaction = transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transakcja o ID " + id + " nie istnieje"));
        transaction.setAmount(transactionDetails.getAmount());
        transaction.setType(transactionDetails.getType());
        transaction.setTag(transactionDetails.getTag());
        transaction.setNote(transactionDetails.getNote());
        return ResponseEntity.ok(transactionRepository.save(transaction));
    }

    // DELETE - usuń transakcję
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        transactionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Transakcja o ID " + id + " nie istnieje"));
        transactionRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}