package com.ptithcm.controller;

import com.ptithcm.model.Book;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.ArrayList;
import java.util.List;
@Controller
public class BookController {
    private List<Book> bookList = new ArrayList<>();
    public BookController(){
        bookList.add(new Book(1,"Truyen Phieu Lieu",89.000,"Nguyen Du"));
        bookList.add(new Book(2,"Cuoc doi roi le",49.000,"toi"));
        bookList.add(new Book(3,"Tan nat cuoc doi",39.000,"Nhan vat toi"));

    }
    @GetMapping("/books")
    public String bookLists(Model model){
        model.addAttribute("listBooks",bookList);
        model.addAttribute("title","Danh sach sach");

        return "book-list";
    }
    @GetMapping("/books/{id}")
    public String bookDetails(@PathVariable("id") int id, Model model) {
        Book book = bookList.stream().filter(b -> b.getId() == id).findFirst().orElse(null);
        model.addAttribute("book", book);
        model.addAttribute("title", "Chi tiết sách");
        return "book-detail";
    }
}
