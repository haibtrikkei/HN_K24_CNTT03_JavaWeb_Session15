package ra.edu.model.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class BookDTO {
    private Long isbn;
    private String bookName;
    private Double price;
}
