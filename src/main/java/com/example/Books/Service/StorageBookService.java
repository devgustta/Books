package com.example.Books.Service;

import com.example.Books.Exceptions.MediaErrorException;
import com.example.Books.Models.BookInfo;
import com.example.Books.Repository.DTO.BookDTO;
import com.example.Books.Repository.BookSQL;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipInputStream;

@Service
public class StorageBookService {

    @Autowired
    BookSQL bookSQL;

    public String storage(MultipartFile file){

        UUID uuid = UUID.randomUUID();
        String newName = uuid.toString() + ".pdf";
        File newFile = new File(newName);
        FileOutputStream fos;

        if (file.getOriginalFilename() == null || !file.getOriginalFilename().endsWith(".pdf") || !"application/pdf".equals(file.getContentType())) {
            throw new MediaErrorException();
        }

        try{
            InputStream inputStream = file.getInputStream(); // inputStream serve para ler dados em binarios dos mais variavdos tipos de arquivos
            fos = new FileOutputStream("C:\\Users\\gsp37\\Documents\\Books\\src\\main\\resources\\books\\"+newFile);

            byte[] buffer = new byte[1024];
            int len;
            while ((len = inputStream.read(buffer)) != -1){
                fos.write(buffer, 0, len); // escreve de zero até o tamanho que len recebeu por ultimo evitando escrita desnecessária e de lixos
            }
        }catch (IOException ex) {
            throw new RuntimeException(ex);
        }
        return newFile.getName();
    }

    public void storageInDB(String uuidName, BookDTO bookDTO){
        BookDTO newBookDTO = new BookDTO(bookDTO.getNameBook(), bookDTO.getNumPages(), bookDTO.getBio(), uuidName);

        int result = bookSQL.InsertBook(newBookDTO);

    }

    public BookDTO bookInfo(String uuidName){

        File f = new File("C:\\Users\\gsp37\\Documents\\Books\\src\\main\\resources\\books\\"+uuidName);
        if(!f.exists() && !f.isDirectory()){
            throw new RuntimeException("Arquivo inexistente");
        }

        BookDTO bookDTO = bookSQL.returnInfo(uuidName);
        return bookDTO;
    }

    public List<BookDTO> searchBook(String nameBook){
        List<BookDTO> bookDTOS = bookSQL.searchBook(nameBook);

        return  bookDTOS;
    }

    public void editBook(BookDTO bookDTO, String bookId){
            if(bookId == null || bookId == ""){
                throw new RuntimeException("ID Invalid");
            }

            if(bookDTO == null){
                throw new RuntimeException("Objeto Inválido");
            }
            bookSQL.editBook(bookDTO, bookId);
    }

}
