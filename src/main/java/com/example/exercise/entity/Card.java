package com.example.exercise.entity;

import com.example.exercise.enums.CardStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Data
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "card")
public class Card {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    @Column(name = "cardId")
    private Long cardId;

    @Column(name = "numberOfCard")
    private Long numberOfCard;

    @ManyToOne(cascade = {CascadeType.MERGE, CascadeType.PERSIST}, fetch = FetchType.EAGER)
    @JoinColumn(name = "user_id")
    private User user;


    @Column(name = "createdDate")
    private LocalDate createdDate;

    @Column(name = "expiryDate")
    private LocalDate expiryDate;

    @Column(name = "status")
    private String status;

    @Column(name = "balanceOfCard")
    private Long balanceOfCard;
}
