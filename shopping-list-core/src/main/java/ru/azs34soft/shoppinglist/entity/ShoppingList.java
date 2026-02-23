package ru.azs34soft.shoppinglist.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.experimental.Accessors;

import java.util.List;

@Accessors(chain = true)
@Data
@NoArgsConstructor
public class ShoppingList {
    private Long id;

    @NonNull
    private String name;

    @NonNull
    private List<ShoppingListItem> items;
}