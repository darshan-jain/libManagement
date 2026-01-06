package com.example.database.domain.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "books")
public class BookEntity {
    @Id
    private String isbn;
    private String title;
    //private Long author_id; //Before JPA
    @ManyToOne(cascade = CascadeType.ALL) //Define a relationship, cascade meaning - all changes to author will also be saved to db
    @JoinColumn(name = "author_id")
    private AuthorEntity authorEntity; //After JPA we can directly use the Author Class

}

//Now we have converted our Book and Author POJO (Plain Old Java Object) to Entities
