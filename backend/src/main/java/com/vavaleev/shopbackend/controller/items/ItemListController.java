package com.vavaleev.shopbackend.controller.items;

import com.vavaleev.shopbackend.model.items.ItemList;
import com.vavaleev.shopbackend.service.items.ItemListService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/itemlist")
@CrossOrigin
public class ItemListController {
    @Autowired
    private ItemListService itemListService;

    @PostMapping("/add")
    public String add(@RequestBody ItemList itemList) {
        itemListService.saveItemList(itemList);
        return "Товар добавлен!";
    }

    @GetMapping("/getall")
    public List<ItemList> getAllOrders() {
        return itemListService.getItemList();
    }
}
