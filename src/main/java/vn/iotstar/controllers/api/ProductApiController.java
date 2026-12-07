package vn.iotstar.controllers.api;

import java.sql.Timestamp;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import vn.iotstar.entity.Category;
import vn.iotstar.entity.Product;
import vn.iotstar.model.Response;
import vn.iotstar.service.ICategoryService;
import vn.iotstar.service.IProductService;
import vn.iotstar.service.IStorageService;

@RestController
@RequestMapping(path = "/api/product")
@Tag(name = "Product API", description = "CRUD RESTful API cho bảng Product")
public class ProductApiController {

    @Autowired
    private IProductService productService;

    @Autowired
    private ICategoryService categoryService;

    @Autowired
    private IStorageService storageService;

    @Operation(summary = "Lấy tất cả sản phẩm (hỗ trợ tìm kiếm theo keyword)")
    @GetMapping
    public ResponseEntity<Response> getAllProduct(@RequestParam(name = "keyword", required = false) String keyword) {
        if (keyword != null && !keyword.trim().isEmpty()) {
            return new ResponseEntity<>(
                    new Response(true, "Thành công", productService.findByProductNameContaining(keyword.trim())),
                    HttpStatus.OK);
        }
        return new ResponseEntity<>(new Response(true, "Thành công", productService.findAll()), HttpStatus.OK);
    }

    @Operation(summary = "Lấy chi tiết 1 sản phẩm theo ID")
    @PostMapping(path = "/getProduct")
    public ResponseEntity<Response> getProduct(@RequestParam("id") Long id) {
        Optional<Product> product = productService.findById(id);
        if (product.isPresent()) {
            return new ResponseEntity<>(new Response(true, "Thành công", product.get()), HttpStatus.OK);
        }
        return new ResponseEntity<>(new Response(false, "Không tìm thấy sản phẩm", null), HttpStatus.NOT_FOUND);
    }

    @Operation(summary = "Thêm mới sản phẩm (có upload ảnh)")
    @PostMapping(path = "/addProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> addProduct(
            @RequestParam("productName") String productName,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam("unitPrice") Double unitPrice,
            @RequestParam(value = "discount", defaultValue = "0") Double discount,
            @RequestParam(value = "description", defaultValue = "") String description,
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("quantity") Integer quantity,
            @RequestParam(value = "status", defaultValue = "1") Short status) {

        if (productName == null || productName.trim().isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Tên sản phẩm không được để trống", null), HttpStatus.BAD_REQUEST);
        }

        Optional<Product> optProduct = productService.findByProductName(productName.trim());
        if (optProduct.isPresent()) {
            return new ResponseEntity<>(new Response(false, "Sản phẩm này đã tồn tại trong hệ thống", optProduct.get()),
                    HttpStatus.BAD_REQUEST);
        }

        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category với ID = " + categoryId, null),
                    HttpStatus.BAD_REQUEST);
        }

        Product product = new Product();
        product.setProductName(productName.trim());
        product.setUnitPrice(unitPrice);
        product.setDiscount(discount);
        product.setDescription(description);
        product.setQuantity(quantity);
        product.setStatus(status);
        product.setCategory(optCategory.get());
        product.setCreateDate(new Timestamp(System.currentTimeMillis()));

        if (imageFile != null && !imageFile.isEmpty()) {
            String uuString = UUID.randomUUID().toString();
            String filename = storageService.getStorageFilename(imageFile, uuString);
            storageService.store(imageFile, filename);
            product.setImages(filename);
        }

        Product saved = productService.save(product);
        return new ResponseEntity<>(new Response(true, "Thêm sản phẩm thành công", saved), HttpStatus.OK);
    }

    @Operation(summary = "Cập nhật sản phẩm theo productId")
    @PutMapping(path = "/updateProduct", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<Response> updateProduct(
            @RequestParam("productId") Long productId,
            @RequestParam("productName") String productName,
            @RequestParam(value = "imageFile", required = false) MultipartFile imageFile,
            @RequestParam("unitPrice") Double unitPrice,
            @RequestParam(value = "discount", defaultValue = "0") Double discount,
            @RequestParam(value = "description", defaultValue = "") String description,
            @RequestParam("categoryId") Long categoryId,
            @RequestParam("quantity") Integer quantity,
            @RequestParam(value = "status", defaultValue = "1") Short status) {

        Optional<Product> optProduct = productService.findById(productId);
        if (optProduct.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy sản phẩm", null), HttpStatus.BAD_REQUEST);
        }

        Optional<Category> optCategory = categoryService.findById(categoryId);
        if (optCategory.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy Category với ID = " + categoryId, null),
                    HttpStatus.BAD_REQUEST);
        }

        Product existing = optProduct.get();
        existing.setProductName(productName.trim());
        existing.setUnitPrice(unitPrice);
        existing.setDiscount(discount);
        existing.setDescription(description);
        existing.setQuantity(quantity);
        existing.setStatus(status);
        existing.setCategory(optCategory.get());

        if (imageFile != null && !imageFile.isEmpty()) {
            String uuString = UUID.randomUUID().toString();
            String filename = storageService.getStorageFilename(imageFile, uuString);
            storageService.store(imageFile, filename);
            existing.setImages(filename);
        }

        Product updated = productService.save(existing);
        return new ResponseEntity<>(new Response(true, "Cập nhật sản phẩm thành công", updated), HttpStatus.OK);
    }

    @Operation(summary = "Xóa sản phẩm theo productId")
    @DeleteMapping(path = "/deleteProduct")
    public ResponseEntity<Response> deleteProduct(@RequestParam("productId") Long productId) {
        Optional<Product> optProduct = productService.findById(productId);
        if (optProduct.isEmpty()) {
            return new ResponseEntity<>(new Response(false, "Không tìm thấy sản phẩm", null), HttpStatus.BAD_REQUEST);
        }
        productService.delete(optProduct.get());
        return new ResponseEntity<>(new Response(true, "Xóa sản phẩm thành công", optProduct.get()), HttpStatus.OK);
    }
}
