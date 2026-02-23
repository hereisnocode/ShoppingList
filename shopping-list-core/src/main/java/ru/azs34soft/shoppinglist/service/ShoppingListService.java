package ru.azs34soft.shoppinglist.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.azs34soft.shoppinglist.entity.ShoppingList;
import ru.azs34soft.shoppinglist.repository.ShoppingListRepository;

import java.util.List;

@Component
@AllArgsConstructor
public class ShoppingListService {
    private final ShoppingListRepository shoppingListRepository;

    public ShoppingList getShoppingList(Long shoppingListId) {
        return shoppingListRepository.getShoppingListById(shoppingListId);
    }

    public List<Long> getShoppingListIdsByUserId(Long userId) {
        return shoppingListRepository.getShoppingListsByUserId(userId);
    }

    public Long getUserIdByUsername(String username) {
        return shoppingListRepository.getUserIdByUsername(username);
    }

    public Long createUser(String username) {
        shoppingListRepository.createUser(username);
        return this.getUserIdByUsername(username);
    }
}
