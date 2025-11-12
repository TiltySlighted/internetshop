package com.vavaleev.shopbackend.service.order;

import com.vavaleev.shopbackend.model.order.ShopOrders;
import com.vavaleev.shopbackend.repository.order.ShopOrdersRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShopOrdersServiceImpl implements ShopOrdersService {


    @Autowired
    private ShopOrdersRepository shopOrdersRepository;

    @Override
    public List<ShopOrders> saveAllOrders(List<ShopOrders> orders) {
        return shopOrdersRepository.saveAll(orders);
    }
    @Override
    public ShopOrders saveShopOrder(ShopOrders shopOrder) {
        return shopOrdersRepository.save(shopOrder);
    }

    @Override
    public List<ShopOrders> getAllOrders() {
        return shopOrdersRepository.findAll();
    }

    @Override
    public List<ShopOrders> getOrdersByOrderId(Long orderId) {
        return shopOrdersRepository.findByOrderId(orderId);
    }
}
