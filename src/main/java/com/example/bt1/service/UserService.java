package com.example.bt1.service;

import com.example.bt1.domain.User;
import com.example.bt1.domain.UserRole;
import com.example.bt1.dto.user.UpdateRoleRequest;
import com.example.bt1.dto.user.UserResponse;
import com.example.bt1.exception.BadRequestException;
import com.example.bt1.exception.ResourceNotFoundException;
import com.example.bt1.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final AuthService authService;

    @Transactional
    public UserResponse updateRole(Long id, UpdateRoleRequest request, String adminEmail) {
        User user = userRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y ngÆ°á»i dÃ¹ng vá»›i id = " + id));
        try {
            UserRole newRole = UserRole.valueOf(request.getRole().trim().toUpperCase());
            user.setRole(newRole);
            User savedUser = userRepository.save(user);
            log.info("Quáº£n trá»‹ viÃªn {} Ä‘Ã£ Ä‘á»•i quyá»n cá»§a {} thÃ nh {}", adminEmail, savedUser.getEmail(), savedUser.getRole().name());
            return authService.toUserResponse(savedUser);
        } catch (IllegalArgumentException ex) {
            throw new BadRequestException("Role khÃ´ng há»£p lá»‡");
        }
    }

    public UserResponse getCurrentUser(String email) {
        User user = userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y ngÆ°á»i dÃ¹ng"));
        return authService.toUserResponse(user);
    }

    public User getUserEntityByEmail(String email) {
        return userRepository.findByEmail(email)
            .orElseThrow(() -> new ResourceNotFoundException("KhÃ´ng tÃ¬m tháº¥y ngÆ°á»i dÃ¹ng"));
    }
}

