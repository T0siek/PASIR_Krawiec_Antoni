package pk.ni.pasir_krawiec_antoni.dto;

import jakarta.validation.constraints.*;
import lombok.Data;

@Data
public class TransactionDTO {

    @NotNull(message = "Kwota nie może być pusta")
    @Min(value = 1, message = "Kwota musi być większa od 0")
    private Double amount;

    @NotNull(message = "Typ transakcji jest wymagany")
    @Pattern(regexp = "INCOME|EXPENSE", message = "Typ musi być INCOME lub EXPENSE")
    private String type;

    @Size(max = 50, message = "Tagi nie mogą przekraczać 50 znaków")
    private String tag;

    @Size(max = 255, message = "Notatka może mieć maksymalnie 255 znaków")
    private String note;
}