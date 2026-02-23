select
    sl.id,
    sl.list_name,
    si.id,
    si.item_name,
    si.item_manufacturer,
    sill.count,
    sill.weight,
    sill.in_cart
from shopping_lists sl
    join shopping_items_lists_links sill
     on sill.shopping_list_id = sl.id
    join shopping_items si
     on si.id = sill.shopping_item_id
where sl.id = ?
order by sill.id desc;