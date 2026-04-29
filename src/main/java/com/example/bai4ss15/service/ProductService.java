package com.example.bai4ss15.service;

import com.example.bai4ss15.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public String applyDiscount(String category, double discount) {

        // Bẫy 1: discount sai
        if (discount < 0 || discount > 100) {
            throw new IllegalArgumentException("Discount không hợp lệ (0-100)");
        }

        // Bẫy 2: category rỗng
        long count = productRepository.countByCategoryAndStatus(category, "ACTIVE");
        if (count == 0) {
            return "Không tìm thấy sản phẩm nào để cập nhật";
        }

        int updated = productRepository.updatePriceByCategory(category, discount);

        return "Cập nhật thành công " + updated + " sản phẩm";
    }
}
