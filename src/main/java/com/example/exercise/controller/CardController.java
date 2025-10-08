package com.example.exercise.controller;

import com.example.exercise.entity.User;
import com.example.exercise.entity.Card;
import com.example.exercise.enums.CardStatus;
import com.example.exercise.service.CardService;
import com.example.exercise.service.UserServiceInterface;
import lombok.AllArgsConstructor;
import lombok.Data;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;
@AllArgsConstructor
@Controller
@Data
public class CardController {
    private final CardService cardService;

    private final UserServiceInterface userService;
    @ModelAttribute("cardStatuses")
    public CardStatus[] cardStatuses() {
        return CardStatus.values();
    }


    @GetMapping("/authHome")
    String home() {
        return "authHome";
    }

    @GetMapping("/card/new")
    public String createCardForm(Model model) {
        Card card = new Card();
        model.addAttribute("card", card);
        return "card";
    }

    @PostMapping("/createCard")
    public String createCard(Model model, Card card) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user= userService.findUserByEmail(authentication.getName());
        System.out.println("Пользователь: " + user);
        System.out.println("ID пользователя: " + user.getId());
        card.setUser(user); // ✅ Устанавливаем владельца карты
        user.addCardToUser(card);
        cardService.createCard(card);
        List<Card> cardList = cardService.getCardsByUser(user);
        System.out.println("Список карт пользователя:");
        for (Card c : cardList) {
            System.out.println("Карта: " + c.getCardId() + ", Пользователь ID: " + c.getUser().getId());
        }
        model.addAttribute("card", card); // для формы
        model.addAttribute("cardList", cardList); // для отображения списка
        System.out.println("Метод createCard вызван. Карта: " + card);
        model.addAttribute("successMessage", "Карта успешно сохранена!");
        return "redirect:/editCard";
    }
    @GetMapping("/createCard")
    public String showCreateCardForm(Model model) {
        model.addAttribute("card", new Card());
        return "editCard"; // имя HTML-шаблона
    }
    @GetMapping("/editCard")
    public String addCard(Model model) {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findUserByEmail(authentication.getName());
        List<Card> cardList = cardService.getCardsByUser(user);
        model.addAttribute("cardList", cardList);
        return "editCard";
    }

    @GetMapping("/directory")
    public String directory(Model model) {
        List<Card> cardList = cardService.listCards();
        model.addAttribute("cardList", cardList);
        return "directory";
    }

    @GetMapping("card-delete/{id}")
    public String deleteCard(@PathVariable("id") Long id, Model model) {
        Card card = cardService.getCardById(id);
        if (card == null) {
            model.addAttribute("errorMessage", "Карта не найдена.");
            return "editCard"; // или другой шаблон
        }
        User user = card.getUser();
        user.getCards().remove(card);
        userService.saveUser(user);
        cardService.deleteCard(id);
        return "redirect:/editCard";
    }

    @GetMapping("/cardUpdate/{id}")
    public String updateCard(@PathVariable("id") Long id, Model model) {
        Card card = cardService.getCardById(id);
        model.addAttribute("card", card);
        return "cardUpdate";
    }

    @PostMapping("/cardUpdate")
    public String updateUserCard(Card card, Model model) {
        cardService.getCardById(card.getCardId());
        if (card.getCardId() == null) {
            model.addAttribute("errorMessage", "Ошибка: ID карты не указан.");
            return "cardUpdate";
        }
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        User user = userService.findUserByEmail(authentication.getName());
        card.setUser(user);
        cardService.updateCard(card);
        return "redirect:/editCard";
    }
    @GetMapping("/cardUpdate")
    public String fallbackUpdateCard(Model model) {
        model.addAttribute("errorMessage", "ID карты не указан.");
        return "cardUpdate";
    }
    @GetMapping("/directoryInput")
    public String createDirectoryForm(Card card, Model model) {
        List<Card> cardList = cardService.listCards();
        model.addAttribute("card", cardList);
        return "directoryInput";
    }

    @PostMapping("/directory")
    public String createDirectory(Model model, Card card) {
        cardService.createCard(card);
        List<Card> cardList = cardService.getAllCards();
        model.addAttribute("cardList", cardList);
        model.addAttribute("card", new Card()); // Add this line
        return "directoryInput";
    }

    @GetMapping("/directoryUpdate/{id}")
    public String updateDirectory(@PathVariable("id") Long id, Model model) {
        Card card = cardService.getCardById(id);
        model.addAttribute("card", card);
        return "directoryUpdate";
    }

    @PostMapping("/directoryUpdate")
    public String updateDirectoryCard(Card card) {
        cardService.updateCard(card);
        return "redirect:/directoryInput";
    }
}
