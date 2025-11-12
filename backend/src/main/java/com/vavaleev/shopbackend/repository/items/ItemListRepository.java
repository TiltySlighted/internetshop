package com.vavaleev.shopbackend.repository.items;

import com.vavaleev.shopbackend.model.items.ItemList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ItemListRepository extends JpaRepository<ItemList,Integer> {
}
