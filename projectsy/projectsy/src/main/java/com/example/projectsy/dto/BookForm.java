package com.example.projectsy.dto;

import com.example.projectsy.entity.Book;
import lombok.AllArgsConstructor;
import lombok.ToString;

@AllArgsConstructor
@ToString
public class BookForm {

    private Long id;
    private String title;
    private String content;
    private String created;
    private String author_id;

    public Book toEntity(){
        return new Book(id, title, content, created, author_id);
    }


}
