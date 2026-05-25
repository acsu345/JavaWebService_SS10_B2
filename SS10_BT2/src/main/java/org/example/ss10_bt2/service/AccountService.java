package org.example.ss10_bt2.service;

import lombok.RequiredArgsConstructor;
import org.example.ss10_bt2.dto.AccountRequest;
import org.example.ss10_bt2.entity.User;
import org.example.ss10_bt2.entity.UserAccount;
import org.example.ss10_bt2.repository.UserAccountRepository;
import org.example.ss10_bt2.repository.UserRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AccountService {

    private final UserRepository userRepository;
    private final UserAccountRepository accountRepository;

    private static final Logger log =
            LoggerFactory.getLogger(AccountService.class);

    public String createAccount(AccountRequest request) {

        User user = userRepository.findById(request.getUserId())
                .orElse(null);

        if (user == null) {
            log.warn("Không tìm thấy user id = {}", request.getUserId());
            return "User không tồn tại";
        }

        UserAccount account = new UserAccount();
        account.setUser(user);
        account.setBalance(request.getBalance());

        accountRepository.save(account);

        log.info("Tạo tài khoản thành công cho user {}", user.getUsername());

        return "Tạo account thành công";
    }
}