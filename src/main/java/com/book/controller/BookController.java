package com.book.controller;

import com.book.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Controller
public class BookController {

    // Khởi tạo dữ liệu mẫu (ít nhất 4 sách)
    private List<Book> books = Arrays.asList(
            new Book(1, "Lập trình Java", "Nguyễn Văn A", 120000),
            new Book(2, "Spring MVC cơ bản", "Trần Văn B", 150000),
            new Book(3, "Thymeleaf nâng cao", "Lê Văn C", 180000),
            new Book(4, "Cấu trúc dữ liệu", "Phạm Văn D", 200000)
    );

    @GetMapping("/books")
    public String listBooks(Model model) {
        model.addAttribute("books", books);
        return "book-list";
    }

    // Trang chi tiết sách theo id
    @GetMapping("/books/{id}")
    public String bookDetail(@PathVariable("id") int id, Model model) {
        Book book = books.stream()
                .filter(b -> b.getId() == id)
                .findFirst()
                .orElse(null);

        model.addAttribute("book", book);
        return "book-detail";
    }
}