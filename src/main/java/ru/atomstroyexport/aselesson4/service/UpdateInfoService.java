package ru.atomstroyexport.aselesson4.service;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import ru.atomstroyexport.aselesson4.domain.RoleInfo;
import ru.atomstroyexport.aselesson4.domain.UserInfo;
import ru.atomstroyexport.aselesson4.repository.RoleInfoRepository;
import ru.atomstroyexport.aselesson4.repository.UserInfoRepository;

import java.time.OffsetDateTime;
import java.util.HashSet;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UpdateInfoService {
    private final UserInfoRepository userInfoRepository;
    private final RoleInfoRepository roleInfoRepository;

    @Transactional
    public UserInfo upsertUser(String keycloakUserId, String username, String email, Set<String> roleCodes) {
        if (roleCodes == null) roleCodes = Set.of();

        Optional<UserInfo> existingOpt = userInfoRepository.findByKeycloakUserId(keycloakUserId);

        if (existingOpt.isEmpty()) {
            UserInfo created = new UserInfo();
            created.setKeycloakUserId(keycloakUserId);
            created.setUsername(username);
            created.setEmail(email);
            created.setActive(true);
            created.setCreatedAt(OffsetDateTime.now());

            Set<RoleInfo> roles = resolveRoles(roleCodes);
            created.getRoles().addAll(roles);

            return userInfoRepository.save(created);
        }


        UserInfo user = existingOpt.get();
        boolean changed = false;

        if (!Objects.equals(user.getUsername(), username)) {
            user.setUsername(username);
            changed = true;
        }
        if (!Objects.equals(user.getEmail(), email)) {
            user.setEmail(email);
            changed = true;
        }

        Set<String> currentRoleCodes = user.getRoles().stream()
                .map(RoleInfo::getCode)
                .collect(Collectors.toSet());

        Set<String> normalizedIncoming = roleCodes.stream()
                .filter(Objects::nonNull)
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .collect(Collectors.toSet());

        if (!currentRoleCodes.equals(normalizedIncoming)) {
            Set<RoleInfo> newRoles = resolveRoles(normalizedIncoming);
            user.getRoles().clear();
            user.getRoles().addAll(newRoles);
            changed = true;
        }

        return changed ? userInfoRepository.save(user) : user;
    }

    private Set<RoleInfo> resolveRoles(Set<String> roleCodes) {
        Set<RoleInfo> roles = new HashSet<>();
        for (String code : roleCodes) {
            RoleInfo role = roleInfoRepository.findByCode(code)
                    .orElseGet(() -> {
                        RoleInfo r = new RoleInfo();
                        r.setCode(code);
                        r.setName(code);
                        return roleInfoRepository.save(r);
                    });
            roles.add(role);
        }
        return roles;
    }
}
