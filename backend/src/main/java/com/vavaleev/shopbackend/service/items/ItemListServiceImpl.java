package com.vavaleev.shopbackend.service.items;

import com.vavaleev.shopbackend.model.items.ItemList;
import com.vavaleev.shopbackend.repository.items.ItemListRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ItemListServiceImpl implements ItemListService {
    @Autowired
    private ItemListRepository itemListRepository;
    @Override
    public ItemList saveItemList(ItemList itemList) {
        return itemListRepository.save(itemList);
    }

    @Override
    public List<ItemList> getItemList() {
        return itemListRepository.findAll();
    }
}
