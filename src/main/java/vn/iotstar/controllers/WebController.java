package vn.iotstar.controllers;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebController {

    @GetMapping("/")
    public String home() {
        return "redirect:/admin/categories";
    }

    @GetMapping("/admin/categories")
    public String categoryAjaxPage() {
        return "admin/category-ajax";
    }

    @GetMapping("/admin/products")
    public String productAjaxPage() {
        return "admin/product-ajax";
    }
}
