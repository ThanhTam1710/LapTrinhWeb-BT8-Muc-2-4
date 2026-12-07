package vn.iotstar.config;

import java.sql.Timestamp;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.repository.CategoryRepository;
import vn.iotstar.repository.ProductRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() == 0) {
            Category c1 = categoryRepository.save(new Category(null, "Laptop & Máy tính", "dell-xps.jpg", null));
            Category c2 = categoryRepository.save(new Category(null, "Điện thoại & Tablet", "iphone-16.jpg", null));
            Category c3 = categoryRepository.save(new Category(null, "Âm thanh & Tai nghe", "sony-xm5.jpg", null));
            Category c4 = categoryRepository.save(new Category(null, "Phụ kiện & Gear", "keychron-q1.jpg", null));
            Category c5 = categoryRepository.save(new Category(null, "Màn hình đồ họa", "lg-ultrawide.jpg", null));

            if (productRepository.count() == 0) {
                Timestamp now = new Timestamp(System.currentTimeMillis());
                productRepository.save(new Product(null, "Laptop Dell XPS 15", 15, 35000000, "dell-xps.jpg", "Màn hình OLED 3.5K, Core i9", 5.0, now, (short) 1, c1));
                productRepository.save(new Product(null, "MacBook Air M3", 20, 28500000, "macbook-air.jpg", "Siêu mỏng nhẹ, pin 18 giờ", 0.0, now, (short) 1, c1));
                productRepository.save(new Product(null, "iPhone 16 Pro Max", 30, 33990000, "iphone-16.jpg", "Titan tự nhiên 256GB chính hãng", 3.0, now, (short) 1, c2));
                productRepository.save(new Product(null, "Samsung Galaxy S24 Ultra", 18, 27990000, "samsung-s24.jpg", "Camera 200MP, bút S-Pen AI", 10.0, now, (short) 1, c2));
                productRepository.save(new Product(null, "Tai nghe Sony WH-1000XM5", 40, 7490000, "sony-xm5.jpg", "Chống ồn chủ động hàng đầu", 0.0, now, (short) 1, c3));
                productRepository.save(new Product(null, "Chuột Logitech MX Master 3S", 50, 2390000, "logitech-mx.jpg", "Chuột không dây đa thiết bị", 0.0, now, (short) 1, c4));
                productRepository.save(new Product(null, "Bàn phím Keychron Q1 Pro", 25, 4200000, "keychron-q1.jpg", "Bàn phím cơ custom nhôm nguyên khối", 5.0, now, (short) 1, c4));
                productRepository.save(new Product(null, "Màn hình LG UltraWide 34", 12, 11500000, "lg-ultrawide.jpg", "Màn hình cong 34 inch QHD", 0.0, now, (short) 1, c5));
            }
        }
    }
}
