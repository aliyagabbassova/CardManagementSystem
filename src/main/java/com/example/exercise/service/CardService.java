package com.example.exercise.service;

import com.example.exercise.entity.Card;
import com.example.exercise.entity.User;

import java.util.List;

public interface CardService {
    Card createCard( Card card);

    List<Card> getAllCards();

    Card getCardById(Long id);

    Card updateCard( Card card);

    void deleteCard(Long id);

    List< Card> listCards();

    List< Card> getCardsByUser(User user);
}
