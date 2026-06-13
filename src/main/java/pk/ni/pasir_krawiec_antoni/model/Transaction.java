package pk.ni.pasir_krawiec_antoni.model;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "transactions")
public class Transaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Double amount;

    @Enumerated(EnumType.STRING)
    private TransactionType type;

    private String tag;
    private String note;
    private LocalDateTime timestamp;

    // Konstruktor bezparametrowy
    public Transaction() {}

    // Konstruktor z parametrami (bez id)
    public Transaction(Double amount, TransactionType type, String tag, String note) {
        this.amount = amount;
        this.type = type;
        this.tag = tag;
        this.note = note;
        this.timestamp = LocalDateTime.now();
    }

    // Gettery i Settery
    public Long getId() { return id; }

    public Double getAmount() { return amount; }
    public void setAmount(Double amount) { this.amount = amount; }

    public TransactionType getType() { return type; }
    public void setType(TransactionType type) { this.type = type; }

    public String getTag() { return tag; }
    public void setTag(String tag) { this.tag = tag; }

    public String getNote() { return note; }
    public void setNote(String note) { this.note = note; }

    public LocalDateTime getTimestamp() { return timestamp; }
    public void setTimestamp(LocalDateTime timestamp) { this.timestamp = timestamp; }
}