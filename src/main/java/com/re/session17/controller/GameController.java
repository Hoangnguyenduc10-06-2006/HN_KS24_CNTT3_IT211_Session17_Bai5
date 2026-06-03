package com.re.session17.controller;
import com.re.session17.model.dto.request.PurchaseRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.annotation.Secured;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/games")
public class GameController {


    @PostMapping("/{gameId}/purchase")
    @PreAuthorize("hasRole('PLAYER') and #purchaseRequest.userId == 1")
    public ResponseEntity<String> purchaseItem(@PathVariable Long gameId, @RequestBody PurchaseRequest purchaseRequest) {
        return ResponseEntity.ok("Mua vật phẩm thành công cho User ID: " + purchaseRequest.getUserId());
    }

    @PutMapping("/comments/{commentId}")
    @PreAuthorize("hasAnyRole('ADMIN', 'GAME_MODERATOR') or #commentOwnerUsername == authentication.name")
    public ResponseEntity<String> updateComment(@PathVariable Long commentId, @RequestParam String commentOwnerUsername) {
        return ResponseEntity.ok("Cập nhật/Kiểm duyệt bình luận thành công!");
    }

    @PostMapping
    @Secured({"ROLE_ADMIN", "ROLE_GAME_MODERATOR"})
    public ResponseEntity<String> createNewGame() {
        return ResponseEntity.ok("Thêm trò chơi mới vào hệ thống thành công!");
    }
}

