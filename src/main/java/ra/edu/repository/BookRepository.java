package ra.edu.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import ra.edu.model.dto.BookInterface;
import ra.edu.model.entity.Book;

import java.util.List;

@Repository
public interface BookRepository extends JpaRepository<Book, Long> {
    Page<Book> findAll(Pageable pageable);

    @Query("select new ra.edu.model.dto.BookDTO(b.isbn,b.bookName,b.price) from Book  b")
    List<Book> getBooksOnly3Fields();

    List<BookInterface> findBooksByPublisher(String publisher);
}
