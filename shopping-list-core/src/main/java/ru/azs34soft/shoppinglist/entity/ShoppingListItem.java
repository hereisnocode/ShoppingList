package ru.azs34soft.shoppinglist.entity;

import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.experimental.Accessors;

import java.math.BigDecimal;

@Accessors(chain = true)
@Data
@NoArgsConstructor
public class ShoppingListItem {

    private Long id;

    @NonNull
    private String itemName;

    private String itemManufacturer;

    private BigDecimal count;

    private BigDecimal weight;
}