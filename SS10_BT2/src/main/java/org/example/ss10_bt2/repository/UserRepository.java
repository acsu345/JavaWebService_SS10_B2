package org.example.ss10_bt2.repository;
import org.example.ss10_bt2.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User, Long> {
}