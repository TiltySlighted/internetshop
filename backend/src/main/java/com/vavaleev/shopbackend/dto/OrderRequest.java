package com.vavaleev.shopbackend.dto;

import java.util.List;

public class OrderRequest {
    private List<OrderItem> items;

    // Конструкторы
    public OrderRequest() {
    }

    public OrderRequest(List<OrderItem> items) {
        this.items = items;
    }

    // Геттеры и сеттеры для items
    public List<OrderItem> getItems() {
        return items;
    }

    public void setItems(List<OrderItem> items) {
        this.items = items;
    }

    // Вложенный статический класс для элемента заказа
    public static class OrderItem {
        private Integer itemId;
        private int amount;

        // Конструкторы
        public OrderItem() {
        }

        public OrderItem(Integer itemId, int amount) {
            this.itemId = itemId;
            this.amount = amount;
        }

        // Геттеры и сеттеры для item_id
        public int getItemId() {
            return itemId;
        }

        public void setItemId(Integer itemId) {
            this.itemId = itemId;
        }

        // Геттеры и сеттеры для amount
        public int getAmount() {
            return amount;
        }

        public void setAmount(int amount) {
            this.amount = amount;
        }

        // Переопределение toString() для удобства отладки
        @Override
        public String toString() {
            return "OrderItem{" +
                    "item_id=" + itemId +
                    ", amount=" + amount +
                    '}';
        }
    }

    // Переопределение toString() для удобства отладки
    @Override
    public String toString() {
        return "OrderRequest{" +
                "items=" + items +
                '}';
    }
}
