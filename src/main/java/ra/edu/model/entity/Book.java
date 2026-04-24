package ra.edu.model.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "books")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long isbn;
    @Column(name = "book_name",length = 100,nullable = false)
    private String bookName;
    @Column(name = "author",length = 50,nullable = false)
    private String author;
    @Column(name = "publisher",length = 100,nullable = false)
    private String publisher;
    @Column(name = "year_publish", nullable = false)
    private Integer yearPublish;
    private Double price;
}
