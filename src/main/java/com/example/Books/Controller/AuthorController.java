package com.example.Books.Controller;

import com.example.Books.Models.AuthorModel;
import com.example.Books.Repository.DTO.AuthorDTO;
import com.example.Books.Repository.DTO.BookDTO;
import com.example.Books.Repository.DTO.TestandoDTO;
import com.example.Books.Service.AuthorService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.ObjectMapper;

@RestController
@RequestMapping("/author")
public class AuthorController {

    @Autowired
    AuthorService authorService;

    @PostMapping(value = "/create")
    public ResponseEntity createAuthor(@Valid @RequestParam("authorDTO")String authorDTOJson){
        // Converte a String do JSON para o objeto BookDTO manualmente
        ObjectMapper objectMapper = new ObjectMapper();
        AuthorDTO authorDTO = objectMapper.readValue(authorDTOJson, AuthorDTO.class);

        authorService.createAuthor(authorDTO);
        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    @PostMapping(value = "/edit")
    public ResponseEntity editAuthor(@Valid @RequestParam("authorDTO")String authorDTOJson){

        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    @PostMapping(value = "/select")
    public ResponseEntity<AuthorModel> selectAuthor(@RequestParam("numero") String idAuthor){
        ObjectMapper objectMapper = new ObjectMapper();
        TestandoDTO testandoDTO = objectMapper.readValue(idAuthor, TestandoDTO.class);
        AuthorModel authorModel = new AuthorModel();
        authorModel = authorService.selectAuthor(testandoDTO.getNumero());

        return new ResponseEntity<>(authorModel, HttpStatus.OK);
    }

}
