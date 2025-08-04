package com.example.book.management.dto;
import com.example.book.management.entity.Author;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AuthorDTO {
    private Long id;

    @NotBlank(message = "Author's name can not be blank")
    private String name;

    @NotBlank(message = "Author's email can not be blank")
    private String email;

    public AuthorDTO(Author author) {
        this.id = author.getId();
        this.name = author.getName();
        this.email = author.getEmail();
    }
}