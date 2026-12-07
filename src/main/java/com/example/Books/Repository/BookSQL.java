package com.example.Books.Repository;


import com.example.Books.Models.BookInfo;
import com.example.Books.Repository.DTO.BookDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class BookSQL {

    @Autowired
    JdbcTemplate jdbcTemplate;

    public int InsertBook(BookDTO bookDTO){
        return jdbcTemplate.update(
                "INSERT INTO book (name_book, num_pages, bio, image_id) VALUES (?,?,?,?)", bookDTO.getNameBook(),
                                                                                     bookDTO.getNumPages(),
                                                                                     bookDTO.getBio(),
                                                                                     bookDTO.getImage_id());
    }

    public BookDTO returnInfo(String uuidName){
        String sql = "SELECT name_book, num_pages, bio, image_id FROM book WHERE image_id = ?";
        BookDTO bookDTO = jdbcTemplate.queryForObject(sql,
                                            BeanPropertyRowMapper.newInstance(BookDTO.class),
                                            uuidName);
        return bookDTO;
    }

    public List<BookDTO> searchBook(String name){
        ArrayList<BookDTO> livros = new ArrayList<>();
        String sql = "SELECT name_book, num_pages, bio, image_id FROM book WHERE name_book ilike ?";
        name = "%" + name + "%";
        List<BookDTO> bookDTOS = jdbcTemplate.query(sql,
                            BeanPropertyRowMapper.newInstance(BookDTO.class),
                            name);

        return bookDTOS;

    }

    public BookDTO searchBookById(String bookId){
        String sql = "SELECT name_book, num_pages, bio, image_id from book WHERE id_book = ?";
        BookDTO resultBook = jdbcTemplate.queryForObject(sql,
                BeanPropertyRowMapper.newInstance(BookDTO.class),
                bookId);

        return resultBook;
    }

    public void editBook(BookDTO bookDTO, String bookId){
        String sql = "UPDATE book SET name_book = ?, num_pages = ? , bio = ? WHERE id_book = ?";
        jdbcTemplate.update(sql,bookDTO.getNameBook(),
                                bookDTO.getNumPages(),
                                bookDTO.getBio(),
                                bookId);

    }

}
