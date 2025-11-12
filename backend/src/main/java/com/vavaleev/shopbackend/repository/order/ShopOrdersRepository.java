package com.vavaleev.shopbackend.repository.order;

import com.vavaleev.shopbackend.model.order.ShopOrders;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ShopOrdersRepository extends JpaRepository<ShopOrders,Integer> {
    List<ShopOrders> findByOrderId(Long orderId);
}
