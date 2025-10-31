package com.example.projectsy.controller;

import com.example.projectsy.dto.BookForm;
import com.example.projectsy.entity.Book;
import com.example.projectsy.repository.BookStoreRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookStoreRepository bookStoreRepository;

    //도서 등록 폼
    @GetMapping("/bookstore/insert")
    public String newBookForm(){
        return "books/insertbook";
    }

    //데이터 조회(메인 페이지)
    @GetMapping("/bookstore")
    public String bookList(Model model){

        List<Book> bookEntityList = (List<Book>)bookStoreRepository.findAll();

        model.addAttribute("bookList", bookEntityList);

        return "books/book";
    }

    //도서 등록하기
    @PostMapping("/bookstore/create")
    public String createBookList(BookForm form){

        // 1. dto를 entity로 변환
        Book book = form.toEntity();

        // 2.repository에게 entity를 DB에 저장하게 함
        Book saved = bookStoreRepository.save(book);
        return "redirect:/bookstore";
    }

    //id로 상세내용 조회하기
    @GetMapping("/bookstore/{id}")
    public String showBookList(@PathVariable Long id, Model model){
        Book bookEntity = bookStoreRepository.findById(id).orElse(null);
        model.addAttribute("bookDetail", bookEntity);

        return "books/showbook";
    }

    //상세페이지에서 수정폼으로 데이터 들고가기
    @GetMapping("/bookstore/{id}/edit")
    public String editBookDetail(@PathVariable Long id, Model model){
        Book bookEntity = bookStoreRepository.findById(id).orElse(null);
        model.addAttribute("bookEdit", bookEntity);

        return "books/editbook";
    }
    
    //수정된 내용 등록하기
    @PostMapping("/bookstore/update")
    public String updateBookDetail(BookForm form){
        Book book = form.toEntity();
        Book updateBook = bookStoreRepository.findById(book.getId()).orElse(null);

        if(updateBook != null){
            bookStoreRepository.save(book);
        }

        return "redirect:/bookstore/" + book.getId();

    }

    //삭제하기
    @GetMapping("/bookstore/{id}/delete")
    public String deleteBookDetail(@PathVariable Long id, RedirectAttributes rattr){
        Book book = bookStoreRepository.findById(id).orElse(null);

        if(book != null){
            bookStoreRepository.delete(book);
            rattr.addFlashAttribute("msg", "선택하신 도서가 삭제되었습니다.");
        }

        return "redirect:/bookstore";
    }








}
