package com.example.book.management.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "Book")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "published_date")
    private LocalDate publishedDate;

    // Quan hệ nhiều-một với Author: Nhiều sách có thể thuộc về một tác giả
    @ManyToOne(fetch = FetchType.LAZY) // Lazy loading để tránh n+1 query, chỉ tải khi cần
    @JoinColumn(name = "author_id", nullable = false) // Ánh xạ tới cột khóa ngoại "author_id"
    private Author author; // Tham chiếu đến đối tượng Author
}
