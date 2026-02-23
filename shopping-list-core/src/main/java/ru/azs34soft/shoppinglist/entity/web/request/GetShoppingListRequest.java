package ru.azs34soft.shoppinglist.entity.web.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class GetShoppingListRequest {
    private String requestId;
    public Long listId;
}
