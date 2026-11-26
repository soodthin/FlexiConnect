package com.soodthin.controllers;

import com.soodthin.dto.response.MomoPaymentResponse;
import com.soodthin.entity.User;
import com.soodthin.entity.Package;
import com.soodthin.repositories.UserRepository;
import com.soodthin.repositories.PackageRepository;
import com.soodthin.services.PaymentTransactionService;
import java.util.Map;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;

@Slf4j
@RestController
@RequestMapping("/api/momo")
public class MomoPaymentController {

    @Value("${FRONTEND_URL:https://flexiconnectweb.onrender.com}")
    private String frontendUrl;

    @Autowired
    private PaymentTransactionService paymentTransactionService;

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PackageRepository packageRepository;

    private User getCurrentUser(Authentication auth) {
        return userRepository.findByEmail(auth.getName())
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

   
    @PostMapping("/create")
    public ResponseEntity<?> createPayment(
            @RequestParam long amount,
            @RequestParam Integer packageId,
            Authentication auth) {
        try {
            User user = getCurrentUser(auth);
            Package pkg = packageRepository.findById(packageId)
                    .orElseThrow(() -> new RuntimeException("Package not found"));

            // URL frontend để MoMo redirect sau khi thanh toán
            String returnUrlSuccess = frontendUrl + "/payment-success";
            String returnUrlFail = frontendUrl + "/payment-failed";

            // Gọi service tạo payment, truyền returnUrl/failUrl
            MomoPaymentResponse payUrl = paymentTransactionService.createPremiumPayment(
                    user, pkg, amount, returnUrlSuccess, returnUrlFail
            );

            return ResponseEntity.ok(Map.of("payUrl", payUrl));
        } catch (Exception e) {
            log.error("❌ Lỗi tạo payment", e);
            return ResponseEntity.status(500).body(Map.of("error", e.getMessage()));
        }
    }

    
    @GetMapping("/confirm")
    public ResponseEntity<?> confirmPayment(@RequestParam Map<String, String> params) {
        try {
            boolean success = paymentTransactionService.handleMomoCallback(params);

            String redirectUrl = success
                    ? frontendUrl + "/payment-success"
                    : frontendUrl + "/payment-failed";

            return ResponseEntity.status(302)
                    .header("Location", redirectUrl)
                    .build();
        } catch (Exception e) {
            log.error("❌ Lỗi confirm callback", e);
            return ResponseEntity.status(302)
                    .header("Location", frontendUrl + "/payment-failed")
                    .build();
        }
    }

    @PostMapping("/callback")
    public ResponseEntity<String> notifyPayment(@RequestBody Map<String, Object> body) {
        try {
            Map<String, String> params = new java.util.HashMap<>();
            if (body != null) {
                for (Map.Entry<String, Object> entry : body.entrySet()) {
                    params.put(entry.getKey(), entry.getValue() != null ? entry.getValue().toString() : "");
                }
            }

            paymentTransactionService.handleMomoCallback(params);
            return ResponseEntity.ok("success");
        } catch (Exception e) {
            log.error("❌ Lỗi IPN callback", e);
            return ResponseEntity.status(500).body("error");
        }
    }
}
