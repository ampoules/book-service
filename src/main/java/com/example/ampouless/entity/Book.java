package com.example.ampouless.entity;


import com.example.ampouless.enums.ReadStatus;
import jakarta.persistence.*;
import lombok.*;

@Builder
@Entity
@Table(name = "book")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(columnDefinition = "text")
    private String title;

    @Column(nullable = false, columnDefinition = "varchar(128)")
    private String author;

    @Column(nullable = false)
    private String genre;

    @Enumerated(EnumType.STRING)
    @Column(name = "read_status")
    private ReadStatus readStatus;
}
