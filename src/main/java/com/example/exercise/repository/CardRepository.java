package com.example.exercise.repository;

import com.example.exercise.entity.Card;
import com.example.exercise.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CardRepository extends JpaRepository<Card, Long> {
    Optional<Card> findByCardId(Long cardId);

    List<Card> findByUser(User user);
}
