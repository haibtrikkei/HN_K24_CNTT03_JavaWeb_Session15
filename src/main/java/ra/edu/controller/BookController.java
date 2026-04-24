package ra.edu.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import ra.edu.model.entity.Book;
import ra.edu.service.BookService;

import java.util.ArrayList;
import java.util.List;

@Controller
@RequestMapping("/books")
public class BookController {
    @Autowired
    private BookService bookService;

    @GetMapping
    public String home(@RequestParam(value = "page",defaultValue = "1")Integer page,
                       Model model){
        Integer pageSize = 10;
        Page<Book> bookPage = bookService.getBooksWithPaging(page - 1, pageSize);
        model.addAttribute("listBooks", bookPage.getContent());
        model.addAttribute("totalBooks",bookPage.getTotalElements());
        List<Integer> listPages = new ArrayList<>();
        for(int i=1;i<=bookPage.getTotalPages();i++){
            listPages.add(i);
        }
        model.addAttribute("listPages",listPages);
        return "listBooks";
    }

    @GetMapping("/init-data")
    public String initData(){
        bookService.initDataBooks();
        return "redirect:/books";
    }

    @GetMapping("/list")
    public String list(@RequestParam(value = "page",defaultValue = "1")Integer page,
                       @RequestParam(value = "sortBy", defaultValue = "isbn")String sortBy,
                       @RequestParam(value = "orderBy", defaultValue = "asc")String orderBy,
                       Model model){
        Integer pageSize = 10;
        Page<Book> bookPage = bookService.getBooksPagingAndSorting(page - 1, pageSize,sortBy,orderBy);
        model.addAttribute("listBooks", bookPage.getContent());
        model.addAttribute("totalBooks",bookPage.getTotalElements());
        List<Integer> listPages = new ArrayList<>();
        for(int i=1;i<=bookPage.getTotalPages();i++){
            listPages.add(i);
        }
        model.addAttribute("listPages",listPages);
        return "listBooksSorting";
    }
}
