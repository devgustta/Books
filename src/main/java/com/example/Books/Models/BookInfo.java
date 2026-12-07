package com.example.Books.Models;

import java.lang.reflect.Array;

public record BookInfo(
                       long idBook,
                       long[] nameAuthor,
                       String nameBook,
                       int numPages,
                       String bio,
                       String imageId,
                       int[] categorias) {

}
