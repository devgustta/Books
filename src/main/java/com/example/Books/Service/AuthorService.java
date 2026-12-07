package com.example.Books.Service;

import com.example.Books.Models.AuthorModel;
import com.example.Books.Repository.AuthorSQL;
import com.example.Books.Repository.DTO.AuthorDTO;
import com.example.Books.Repository.Enumeration.StatusAccount;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.RequestParam;

import java.nio.file.Files;
import java.nio.file.Path;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Date;
import java.util.UUID;


@Service
public class AuthorService {

    @Autowired
    AuthorSQL authorSQL;

    public void createAuthor(AuthorDTO authorDTO){

        // quando implementarmos o usuario voltar aqui e verificar se o usuário ja tem um perfil, se tiver não deixa ele criar outro

      //  Date date = LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd"));

        LocalDate date = LocalDate.now();
        StatusAccount status = StatusAccount.ACTIVE;
        String trimName = StringUtils.capitalize(authorDTO.getAuthorName()).trim();

        if(authorSQL.checkingExistence(trimName) == 0) {
            // lancar uma excessão personalizada aqui

        }

        // essa classe irá ser usada para persistencia no banco de dados
        AuthorModel authorModel = new AuthorModel(
                trimName,
                authorDTO.getAuthorBio().trim(),
                "Gustavo", // buscar o nome no bando de usuario
                status.getValue(),
                date
        );

        authorSQL.createAuthor(authorModel);

    }

    public AuthorModel selectAuthor(String idAuthor){
        int id = Integer.parseInt(idAuthor);
        AuthorModel authorModel = authorSQL.selectAuthor(id);

        return authorModel;
    }

}
