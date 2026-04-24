package ra.edu.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.w3c.dom.stylesheets.LinkStyle;
import ra.edu.model.entity.Book;
import ra.edu.repository.BookRepository;
import ra.edu.service.BookService;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

@Service
public class BookServiceImpl implements BookService {
    @Autowired
    private BookRepository bookRepository;

    @Override
    public Page<Book> getBooksWithPaging(Integer page, Integer pageSize) {
        if(page==null){
            page = 0;
        }
        Pageable pageable = PageRequest.of(page, pageSize);
        return bookRepository.findAll(pageable);
    }

    @Override
    public void initDataBooks() {
        List<Book> books = new ArrayList<>();
        Random r = new Random();
        for(int i=1;i<=500;i++){
            Book book = new Book(null,"Sách lập trình "+i,"Tác giả "+r.nextInt(1,10),"Nhà xuất bản: "+r.nextInt(1,10),r.nextInt(2020,2025),(double)r.nextInt(50000,500000));
            books.add(book);
        }

        bookRepository.saveAll(books);
    }

    @Override
    public Page<Book> getBooksPagingAndSorting(Integer page, Integer pageSize, String sortBy, String orderBy) {
        Pageable pageable;
        Sort sort = null;

        switch (sortBy){
            case "isbn":
                sort = Sort.by("isbn");
                break;
            case "bookName":
                sort = Sort.by("bookName");
                break;
            case "author":
                sort = Sort.by("author");
                break;
            case "publisher":
                sort = Sort.by("publisher");
                break;
            case "yearPublish":
                sort = Sort.by("yearPublish");
                break;
            case "price":
                sort = Sort.by("price");
                break;
        }

        switch (orderBy){
            case "asc":
                sort.ascending();
                break;
            case "desc":
                sort.descending();
                break;
        }

        pageable = PageRequest.of(page, pageSize,sort);
        return bookRepository.findAll(pageable);
    }
}
