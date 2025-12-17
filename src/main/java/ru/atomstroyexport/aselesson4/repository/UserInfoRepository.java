package ru.atomstroyexport.aselesson4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.atomstroyexport.aselesson4.domain.UserInfo;

import java.util.Optional;

public interface UserInfoRepository extends JpaRepository<UserInfo, Long> {
    Optional<UserInfo> findByKeycloakUserId(String keycloakUserId);
}