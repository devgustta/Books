package com.example.Books.Repository.DTO;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.lang.reflect.Array;
import java.util.ArrayList;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class BookDTO {

    //String nameAuthor;
    String nameBook;
    int numPages;
    String bio;
    String image_id;
    //int[] categorias = new int[10];
    //String[] idAutores = new String[10];
}
