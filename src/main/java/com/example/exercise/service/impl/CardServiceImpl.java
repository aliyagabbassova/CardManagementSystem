package com.example.exercise.service.impl;

import com.example.exercise.entity.Card;
import com.example.exercise.entity.User;
import com.example.exercise.repository.CardRepository;
import com.example.exercise.service.CardService;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
@Service
@RequiredArgsConstructor

public class CardServiceImpl implements CardService {
    @Autowired
    private final CardRepository cardRepository;

    @Transactional
    @Override
    public Card createCard(Card card) {
        card.setCreatedDate(LocalDate.now());
        return cardRepository.save(card);
    }

    @Override
    public List<Card> getAllCards() {
        return (List<Card>) cardRepository.findAll();
    }

    @Override
    public Card getCardById(Long id) {
        return cardRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Task with ID " + id + " not found"));
    }

    @Override
    public Card updateCard(Card card) {
        Card cardByID = getCardById(card.getCardId());
        cardByID .setCreatedDate(card.getCreatedDate());

        // Обновляем только изменяемые поля
        cardByID.setCardId(card.getCardId());
        cardByID.setNumberOfCard(card.getNumberOfCard());
        cardByID.setCreatedDate(card.getCreatedDate());
        cardByID.setExpiryDate(card.getExpiryDate());
        cardByID.setStatus(card.getStatus());
        cardByID.setUser(card.getUser());
        cardByID.setBalanceOfCard(card.getBalanceOfCard());

        // Не меняем пользователя, если он не указан
        if (card.getUser() != null) {
            cardByID.setUser(card.getUser());
        }

       // Сохраняем обновленный объект
        return cardRepository.save(cardByID);
    }

    @Override
    public void deleteCard(Long id) {
        cardRepository.deleteById(id);
    }

    @Override
    public List<Card> listCards() {
        return (List<Card>) cardRepository.findAll();
    }

    @Override
    public List<Card> getCardsByUser(User user) {
        return cardRepository.findByUser(user);
    }

}


