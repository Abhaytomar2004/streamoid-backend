package com.streamoid.products.controller;

import com.streamoid.products.dto.UploadResult;
import com.streamoid.products.model.Product;
import com.streamoid.products.repository.ProductRepository;
import com.streamoid.products.service.CsvService;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

@RestController
public class ProductController {

    private final CsvService csvService;
    private final ProductRepository repo;

    public ProductController(CsvService csvService, ProductRepository repo) {
        this.csvService = csvService;
        this.repo = repo;
    }

    @PostMapping("/upload")
    public UploadResult upload(@RequestParam("file") MultipartFile file) {
        return csvService.upload(file);
    }

    @GetMapping("/products")
    public List<Product> all(
            @RequestParam(name = "page", defaultValue = "0") int page,
            @RequestParam(name = "limit", defaultValue = "10") int limit) {
        return repo.findAll(PageRequest.of(page, limit)).getContent();
    }

    @GetMapping("/products/search")
    public List<Product> search(
            @RequestParam(name = "brand", required = false) String brand,
            @RequestParam(name = "color", required = false) String color,
            @RequestParam(name = "minPrice", required = false) Integer minPrice,
            @RequestParam(name = "maxPrice", required = false) Integer maxPrice) {

        if (brand != null) return repo.findByBrandIgnoreCase(brand);
        if (color != null) return repo.findByColorIgnoreCase(color);
        if (minPrice != null && maxPrice != null) return repo.findByPriceBetween(minPrice, maxPrice);

        return List.of();
    }
}
