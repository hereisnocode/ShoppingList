package ru.azs34soft.shoppinglist.enumeration;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public enum Query {
    INSERT_USER("query/insertUser.sql"),
    GET_SHOPPING_LISTS_BY_USER_ID("query/getShoppingListsByUserId.sql"),
    GET_SHOPPING_LIST_WITH_ITEMS("query/getShoppingListWithItems.sql"),
    SET_IN_CART("query/setInCart.sql"),
    GET_USER_ID_BY_USERNAME("query/getUserIdByUsername.sql");

    private final String queryPath;
}
