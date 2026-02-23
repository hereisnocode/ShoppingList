package ru.azs34soft.shoppinglist.mapper;

import org.springframework.stereotype.Component;
import ru.azs34soft.shoppinglist.entity.ShoppingList;
import ru.azs34soft.shoppinglist.entity.ShoppingListItem;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Component
public class ShoppingListMapper {

    public ShoppingList mapResultToShoppingList(ResultSet resultSet) throws SQLException {

        String shoppingListName = resultSet.getString("name");
        Long shoppingListId = resultSet.getLong("id");
        resultSet.first();
        List<ShoppingListItem> itemsList = new ArrayList<>();
        while (!resultSet.isLast()) {
            ShoppingListItem item = new ShoppingListItem();
            item.setId(resultSet.getLong(""));
            resultSet.next();
        }
        return new ShoppingList()
                .setId(shoppingListId)
                .setName("name")
                .setItems(itemsList);
    }
}
