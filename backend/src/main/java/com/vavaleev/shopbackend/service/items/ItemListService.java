package com.vavaleev.shopbackend.service.items;

import com.vavaleev.shopbackend.model.items.ItemList;

import java.util.List;

public interface ItemListService {
    public ItemList saveItemList(ItemList itemList);
    public List<ItemList> getItemList();
}
