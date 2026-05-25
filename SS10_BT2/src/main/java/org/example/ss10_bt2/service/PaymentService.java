package org.example.ss10_bt2.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.PaymentRequest;
import org.example.ss10_bt2.entity.Order;
import org.example.ss10_bt2.entity.UserAccount;
import org.example.ss10_bt2.repository.OrderRepository;
import org.example.ss10_bt2.repository.UserAccountRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final OrderRepository orderRepository;
    private final UserAccountRepository accountRepository;

    private static final Logger log =
            LoggerFactory.getLogger(PaymentService.class);

    @Transactional
    public String pay(PaymentRequest request) {

        try {

            Order order = orderRepository.findById(request.getOrderId())
                    .orElse(null);

            if (order == null) {
                log.warn("Không tìm thấy order");
                return "Order không tồn tại";
            }

            if (!order.getUser().getId().equals(request.getUserId())) {
                log.warn("User không sở hữu order");
                return "Bạn không được thanh toán order này";
            }

            if (order.getStatus().equals("PAID")) {
                log.warn("Order đã thanh toán");
                return "Order đã PAID";
            }

            UserAccount account =
                    accountRepository.findByUserId(request.getUserId())
                            .orElse(null);

            if (account == null) {
                log.warn("Không tìm thấy tài khoản");
                return "Account không tồn tại";
            }

            if (account.getBalance() < request.getAmount()) {
                log.warn("Không đủ tiền");
                return "Số dư không đủ";
            }

            // GIẢ LẬP LỖI DB
            if (request.getAmount() == 9999) {
                throw new RuntimeException("Đứt kết nối DB");
            }

            account.setBalance(
                    account.getBalance() - request.getAmount());

            order.setStatus("PAID");

            accountRepository.save(account);
            orderRepository.save(order);

            log.info("Thanh toán thành công order id = {}",
                    order.getId());

            return "Thanh toán thành công";

        } catch (Exception e) {

            log.error("Lỗi hệ thống khi thanh toán", e);

            throw e;
        }
    }
}