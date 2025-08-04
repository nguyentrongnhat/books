package com.example.book.management.controller;
import com.example.book.management.dto.AuthorDTO;
import com.example.book.management.service.AuthorService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/authors")
@AllArgsConstructor
public class AuthorController {
   private final AuthorService authorService;

   @GetMapping("")
   public List<AuthorDTO>getAllAuthor() {
      return authorService.getAllAuthors();
   }

   @PostMapping("")
   public AuthorDTO createAuthor(@Valid @RequestBody AuthorDTO authorDTO) {
      return authorService.createAuthor(authorDTO);
   }

   @DeleteMapping("/{authorId}")
   public AuthorDTO deleteAuthor(@PathVariable Long authorId) {
      return authorService.deleteAuthor(authorId);
   }
}
