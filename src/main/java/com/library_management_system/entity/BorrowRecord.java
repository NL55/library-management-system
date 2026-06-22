package com.library_management_system.entity;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BorrowRecord {
@Id
@GeneratedValue(strategy=GenerationType.IDENTITY)
private Long id;
private LocalDate borrowDate;
private LocalDate returnDate;
private String active;
@ManyToOne
@JoinColumn(name = "user_id")
private User user;
@ManyToOne
@JoinColumn(name = "book_id")
private Book book;
}
