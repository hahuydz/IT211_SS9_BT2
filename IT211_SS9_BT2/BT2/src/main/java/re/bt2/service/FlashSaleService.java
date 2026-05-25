package re.bt2.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;


@Service
public class FlashSaleService {
    private static final Logger logger = (Logger) LoggerFactory.getLogger(FlashSaleService.class);

    public void applyDiscount(String userId, String code) {
        if (code.equals("VIP")) {
            logger.info("Áp dụng mã giảm giá thành công cho user: {}", userId);
        } else if (code.equals("EXPIRED")) {
            logger.warn("Mã giảm giá đã hết hạn: {}", code);
        } else {
            logger.error(
                    "Lỗi mất kết nối DB khi kiểm tra mã: {}",
                    code
            );
        }
    }
}
