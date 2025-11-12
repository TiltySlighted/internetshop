package com.vavaleev.shopbackend.model.order;

import com.vavaleev.shopbackend.model.items.ItemList;
import jakarta.persistence.*;

@Entity
@Table(schema = "orders")
public class ShopOrders {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long recordId;
    private Long orderId;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "item_id", referencedColumnName = "id")
    private ItemList itemList;
    private int amount;

    public ShopOrders() {}

    public ShopOrders(Long orderId, ItemList itemList, int amount) {
        this.orderId = orderId;
        this.itemList = itemList;
        this.amount = amount;
    }

    public Long getRecordId() {
        return recordId;
    }

    public void setRecordId(Long recordId) {
        this.recordId = recordId;
    }

    public Long getOrderId() {
        return orderId;
    }

    public void setOrderId(Long orderId) {
        this.orderId = orderId;
    }

    public ItemList getItemList() {
        return itemList;
    }

    public void setItemList(ItemList itemList) {
        this.itemList = itemList;
    }

    public int getAmount() {
        return amount;
    }

    public void setAmount(int amount) {
        this.amount = amount;
    }
}
