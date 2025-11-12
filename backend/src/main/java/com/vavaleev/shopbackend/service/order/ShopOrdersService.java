package com.vavaleev.shopbackend.service.order;

import com.vavaleev.shopbackend.model.order.ShopOrders;

import java.util.List;

public interface ShopOrdersService {
    ShopOrders saveShopOrder(ShopOrders shopOrder);
    List<ShopOrders> getAllOrders();
    List<ShopOrders> getOrdersByOrderId(Long orderId);
    List<ShopOrders> saveAllOrders(List<ShopOrders> orders);
}
