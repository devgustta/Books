package com.example.Books.Repository.DTO;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
public class AuthorDTO {

    @NotBlank
    String authorName;

    String authorBio;

}
