package ru.atomstroyexport.aselesson4.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.atomstroyexport.aselesson4.domain.RoleInfo;

import java.util.Optional;

public interface RoleInfoRepository extends JpaRepository<RoleInfo, Long> {
    Optional<RoleInfo> findByCode(String roleName);
}
