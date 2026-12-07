package com.example.Books.Repository;

import com.example.Books.Models.AuthorModel;
import com.example.Books.Repository.DTO.AuthorDTO;
import com.example.Books.Repository.DTO.BookDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

@Repository
public class AuthorSQL {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public void createAuthor(AuthorModel authorModel) {
        jdbcTemplate.update("INSERT INTO author (author_name, author_bio, createdat, display_name, status) VALUES (?,?,?,?,?)",
                authorModel.getAuthor_name(),
                authorModel.getAuthorBio(),
                authorModel.getCreated_at(),
                authorModel.getDisplay_name(),
                authorModel.getStatus());

        //java.sql.Date.valueOf(authorModel.getCreated_at()),
    }


    public AuthorModel selectAuthor(int idAuthor){
        AuthorModel authorModel = jdbcTemplate.queryForObject("SELECT author_name, author_bio, created_at, display_name, status FROM author WHERE id_author = ?",
                BeanPropertyRowMapper.newInstance(AuthorModel.class),
                idAuthor);

        return authorModel;
    }

    public int checkingExistence(String name){
        int exist = jdbcTemplate.queryForObject("SELECT author_name FROM author WHERE author_name = ?",
                                                BeanPropertyRowMapper.newInstance(Integer.class),
                                                name);

        return exist;
    }

}


/*
*
* UPDATE users
SET name = COALESCE(:name, name),
    bio  = COALESCE(:bio, bio)
WHERE id = :authenticatedUserId;
*
* Se :bio for NULL, o COALESCE(:bio, bio) mantém a bio que já está no banco. (Atenção: se o usuário puder limpar a bio enviando string vazia "" ou um comando explícito de limpar, trate isso antes da query para não confundir "manter" com "apagar").
*
*
* */
