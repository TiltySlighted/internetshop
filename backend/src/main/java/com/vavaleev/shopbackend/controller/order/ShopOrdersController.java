package com.vavaleev.shopbackend.controller.order;

import com.vavaleev.shopbackend.model.items.ItemList;
import com.vavaleev.shopbackend.model.order.ShopOrders;
import com.vavaleev.shopbackend.repository.items.ItemListRepository;
import com.vavaleev.shopbackend.service.order.ShopOrdersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.vavaleev.shopbackend.dto.OrderRequest;

import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/shoporder")
@CrossOrigin
public class ShopOrdersController {
    @Autowired
    private ShopOrdersService shopOrdersService;
    @Autowired
    private ItemListRepository itemListRepository; // Репозиторий для товаров

    // Для генерации orderId
    private AtomicLong orderIdCounter = new AtomicLong(1);

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody OrderRequest request) {
        try {
            //Увеличиваем счетчик на каждый запрос
            Long currentOrderId = orderIdCounter.getAndIncrement();

            List<ShopOrders> orders = request.getItems().stream()
                    .map(itemDto -> {
                        ItemList item = itemListRepository.findById(itemDto.getItemId())
                                .orElseThrow(() -> new RuntimeException("Товар не найден: " + itemDto.getItemId()));

                        return new ShopOrders(
                                currentOrderId,
                                item,
                                itemDto.getAmount()
                        );
                    })
                    .collect(Collectors.toList());

            shopOrdersService.saveAllOrders(orders);
            return ResponseEntity.ok("Заказ #" + currentOrderId + " добавлен!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/getall")
    public List<ShopOrders> getAllOrders() {
        return shopOrdersService.getAllOrders();
    }
}
