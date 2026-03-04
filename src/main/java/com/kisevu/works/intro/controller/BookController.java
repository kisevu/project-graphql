package com.kisevu.works.intro.controller;
/*
*
@author ameda
@project graphqpl
*
*/

import com.kisevu.works.intro.entity.Author;
import com.kisevu.works.intro.entity.Book;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import java.util.List;
import java.util.Optional;

@Controller
public class BookController {

    @QueryMapping
    public List<Book> books(){
        return Book.books;
    }

    @QueryMapping
    public Optional<Book> bookById(@Argument Integer id){
        return Book.bookById(id);
    }

    @SchemaMapping
    public Optional<Author> author(Book book){
        return Author.getAuthorById(book.authorId());
    }
}
