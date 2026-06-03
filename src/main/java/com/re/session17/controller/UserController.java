package com.re.session17.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/users")
public class UserController {

    @DeleteMapping("/{userId}")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<String> banUserAccount(@PathVariable Long userId) {
        return ResponseEntity.ok("Đã khóa tài khoản người dùng có ID: " + userId);
    }

    @GetMapping("/dashboard-statistics")
    @Secured("ROLE_ADMIN")
    public ResponseEntity<String> getSystemStatistics() {
        return ResponseEntity.ok("Dữ liệu thống kê hệ thống nhạy cảm dành cho Quản trị viên.");
    }
}