package org.example.it211_session09_bai2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class DemoService {

    private static final Logger logger = LoggerFactory.getLogger(DemoService.class);

    public void checkDiscountCode(String userId, String code) {

        logger.info("Bắt đầu kiểm tra mã giảm giá: {} cho user: {}", code, userId);

        try {
            if (code.equals("VIP")) {
                logger.info("Áp dụng thành công cho user: {}", userId);

            } else if (code.equals("EXPIRED")) {
                logger.warn("Mã giảm giá đã hết hạn: {}", code);

            } else {
                logger.error("Lỗi mất kết nối DB khi check mã: {}", code);
            }
        } catch (Exception e) {
            logger.error("Hệ thống xảy ra lỗi nghiêm trọng khi xử lý mã: {}", code, e);
        }
    }
}