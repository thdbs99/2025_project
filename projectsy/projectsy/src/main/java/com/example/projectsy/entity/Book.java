package com.example.projectsy.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@AllArgsConstructor
@ToString
@NoArgsConstructor
@Getter
@Setter
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String title;

    @Column
    private String content;

    @Column
    private String created;

    @Column
    private String author_id;



    public Book(String title, String content, String created, String author_id) {
        this.title = title;
        this.content = content;
        this.created = created;
        this.author_id = author_id;
    }

}


