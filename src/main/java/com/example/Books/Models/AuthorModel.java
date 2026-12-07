package com.example.Books.Models;

import com.example.Books.Repository.Enumeration.StatusAccount;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.Date;


@Data
@AllArgsConstructor
@NoArgsConstructor
public class AuthorModel {

    String author_name;
    String authorBio;
    String display_name; // caso o nome de usuario seja diferente do nome artistico
    int status;
    LocalDate created_at;

}
