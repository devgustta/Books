package com.example.Books.Controller;

import com.example.Books.Repository.DTO.BookDTO;
import com.example.Books.Service.StorageBookService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import tools.jackson.databind.ObjectMapper;

import java.util.List;

@RestController
public class StorageController {

    @Autowired
    StorageBookService storageBookService;

    @PostMapping(value = "/upload", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<String>saveBook(@Valid @RequestParam("file")MultipartFile file, @RequestParam("bookDTO")String bookDtoJson){

        // Converte a String do JSON para o objeto BookDTO manualmente
        ObjectMapper objectMapper = new ObjectMapper();
        BookDTO bookDTO = objectMapper.readValue(bookDtoJson, BookDTO.class);

        String name = storageBookService.storage(file);
        storageBookService.storageInDB(name, bookDTO);

        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    @PostMapping(value = "/edit")
    public ResponseEntity<String>editBook(@Valid @RequestParam("editedBook") String editedBookDto, @RequestParam("bookId") String bookId){
        ObjectMapper objectMapper = new ObjectMapper();
        BookDTO bookDTO = objectMapper.readValue(editedBookDto, BookDTO.class);

        storageBookService.editBook(bookDTO, bookId);

        return new ResponseEntity<>("success", HttpStatus.OK);
    }

    @PostMapping(value = "/retrieve")
    public ResponseEntity<BookDTO> returnInfoBook(@RequestParam("uuidName") String uuidName){

        if(uuidName == null  || uuidName == ""){
            throw new RuntimeException("Valor inválido");
        }
        BookDTO bookDTO = storageBookService.bookInfo(uuidName);
        return ResponseEntity.ok().body(bookDTO);
    }

    @PostMapping(value = "/search")
    public ResponseEntity<List<BookDTO>> searchBook(@RequestParam("nameBook") String nameBook){

        if(nameBook == null || nameBook == ""){
            throw new RuntimeException("Nome Inválido");
        }

        List<BookDTO> bookDTOS = storageBookService.searchBook(nameBook);

        return ResponseEntity.ok().body(bookDTOS);

    }


}
