package com.example.book.management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "Author")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    // Quan hệ một-nhiều với Book: Một tác giả có thể có nhiều sách
    // mappedBy trỏ đến trường 'author' trong lớp Book
    // CascadeType.ALL: Khi thực hiện thao tác trên Author, thao tác tương tự cũng áp dụng cho Book liên quan
    // orphanRemoval = true: Nếu một Book bị gỡ khỏi danh sách books của Author, nó sẽ bị xóa khỏi DB
    @OneToMany(mappedBy = "author", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Book> books;
}