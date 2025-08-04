package com.example.book.management.service.impl;

import com.example.book.management.dto.AuthorDTO;
import com.example.book.management.entity.Author;
import com.example.book.management.repository.AuthorRepository;
import com.example.book.management.service.AuthorService;
import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AuthorServiceImpl implements AuthorService {

    private final AuthorRepository authorRepository;
    private final ModelMapper modelMapper;

    @Override
    public List<AuthorDTO> getAllAuthors() {
        return authorRepository.findAll().stream()
                .map(author -> modelMapper.map(author, AuthorDTO.class))
                .toList();
    }

    @Override
    public Optional<AuthorDTO> getAuthorById(Long id) {
        return authorRepository.findById(id)
                .map(author -> modelMapper.map(author, AuthorDTO.class));
    }

    @Override
    @Transactional
    public AuthorDTO createAuthor(AuthorDTO authorDTO) {
        Author author = modelMapper.map(authorDTO, Author.class);
        Author savedAuthor = authorRepository.save(author);
        return new AuthorDTO(savedAuthor);
    }

    @Override
    @Transactional
    public AuthorDTO updateAuthor(Long id, AuthorDTO authorDTO) {
        return authorRepository.findById(id).map(existingAuthor -> {
            existingAuthor.setName(authorDTO.getName());
            existingAuthor.setEmail(authorDTO.getEmail());

            Author updatedAuthor = authorRepository.save(existingAuthor);
            return new AuthorDTO(updatedAuthor);
        }).orElseThrow(() -> new EntityNotFoundException("Author not found with id " + id));
    }

    @Override
    @Transactional
    public AuthorDTO deleteAuthor(Long id) {
        Optional<Author> checkExistAuthor = authorRepository.findById(id);
        if (checkExistAuthor.isEmpty()) {
            throw new EntityNotFoundException("Author not found with id " + id);
        }
        authorRepository.deleteById(id);
        return modelMapper.map(checkExistAuthor, AuthorDTO.class);
    }

}
