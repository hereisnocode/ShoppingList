package ru.azs34soft.shoppinglist.repository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Component;
import ru.azs34soft.shoppinglist.component.QueryComponent;
import ru.azs34soft.shoppinglist.datasource.UniversalQueryExecutor;
import ru.azs34soft.shoppinglist.entity.ShoppingList;
import ru.azs34soft.shoppinglist.mapper.ShoppingListMapper;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import static ru.azs34soft.shoppinglist.enumeration.Query.GET_SHOPPING_LISTS_BY_USER_ID;
import static ru.azs34soft.shoppinglist.enumeration.Query.GET_SHOPPING_LIST_WITH_ITEMS;
import static ru.azs34soft.shoppinglist.enumeration.Query.INSERT_USER;
import static ru.azs34soft.shoppinglist.enumeration.Query.SET_IN_CART;
import static ru.azs34soft.shoppinglist.enumeration.Query.GET_USER_ID_BY_USERNAME;

@Component
@AllArgsConstructor
public class ShoppingListRepository {
    private final UniversalQueryExecutor universalQueryExecutor;
    private final ShoppingListMapper shoppingListMapper;
    private final QueryComponent queryComponent;

    public void createUser(String name) {
        universalQueryExecutor.executeUpdate(
                queryComponent.readQueryFromResource(INSERT_USER.getQueryPath()),
                new String[]{name}
        );
    }

    public List<Long> getShoppingListsByUserId(Long userId) {
        try (ResultSet resultSet = universalQueryExecutor.executeSelect(
                GET_SHOPPING_LISTS_BY_USER_ID.getQueryPath(),
                new Long[]{userId})) {
            List<Long> shoppingListIds = new ArrayList<>();
            do {
                shoppingListIds.add(resultSet.getLong("id"));
                resultSet.next();
            } while (!resultSet.isLast());
            return shoppingListIds;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public ShoppingList getShoppingListById(Long shoppingListId) {
        try (ResultSet resultSet = universalQueryExecutor.executeSelect(
                GET_SHOPPING_LIST_WITH_ITEMS.getQueryPath(),
                new Long[]{shoppingListId})) {
            return shoppingListMapper.mapResultToShoppingList(resultSet);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public Long getUserIdByUsername(String username) {
        try (ResultSet resultSet = universalQueryExecutor.executeSelect(
                GET_USER_ID_BY_USERNAME.getQueryPath(),
                new String[]{username})) {
            return resultSet.getLong("name");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public void setInCart(Long shoppingListId, Long shoppingItemId) {
        universalQueryExecutor.executeUpdate(
                queryComponent.readQueryFromResource(SET_IN_CART.getQueryPath()),
                new Long[]{shoppingListId, shoppingItemId}
        );
    }

}
