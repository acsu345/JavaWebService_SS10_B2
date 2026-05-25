package org.example.ss10_bt2.service;

import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.OrderRequest;
import org.example.ss10_bt2.entity.Order;
import org.example.ss10_bt2.entity.User;
import org.example.ss10_bt2.repository.OrderRepository;
import org.example.ss10_bt2.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final UserRepository userRepository;
    private final OrderRepository orderRepository;

    private static final Logger log =
            LoggerFactory.getLogger(OrderService.class);

    public String createOrder(OrderRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElse(null);

        if (user == null) {
            log.warn("Không tìm thấy user id = {}", request.getUserId());
            return "User không tồn tại";
        }

        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(request.getTotalAmount());
        order.setStatus("PENDING");

        orderRepository.save(order);

        log.info("Tạo order thành công");

        return "Tạo order thành công";
    }
}