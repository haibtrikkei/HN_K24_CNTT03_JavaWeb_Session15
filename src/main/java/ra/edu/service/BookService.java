package ra.edu.service;

import org.springframework.data.domain.Page;
import ra.edu.model.entity.Book;

public interface BookService {
    Page<Book> getBooksWithPaging(Integer page, Integer pageSize);

    void initDataBooks();

    Page<Book> getBooksPagingAndSorting(Integer page, Integer pageSize, String sortBy, String orderBy);
}
