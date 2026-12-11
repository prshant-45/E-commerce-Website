package com.pk.product_service.service;

import com.pk.product_service.dto.InventoryResponse;
import com.pk.product_service.dto.ProductResponse;
import com.pk.product_service.model.Product;
import com.pk.product_service.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@RequiredArgsConstructor
@Service
public class ProductService {
    @Autowired
    private final ProductRepository productRepository;

    public ProductResponse createProduct(Product productRequest){
        Product product=Product.builder()
                .name(productRequest.getName())
                .description(productRequest.getDescription())
                .price(productRequest.getPrice())
                .stockQuantity(productRequest.getStockQuantity())
                .build();

        Product savedProduct =productRepository.save(product);
        return mapToProductResponse(savedProduct);
    }

    public List<ProductResponse> getAllProducts(){
        return productRepository.findAll().stream()
                .map(this::mapToProductResponse)
                .toList();//Clean Java 16+ Stream syntax
    }

    private ProductResponse mapToProductResponse(Product product) {
        return ProductResponse.builder()
                .id(product.getId())
                .skuCode(product.getSkuCode())
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .stockQuantity(product.getStockQuantity())
                .build();
    }

    public List<InventoryResponse> isInStock(List<String> skuCodes) {
        return productRepository.findBySkuCodeIn(skuCodes).stream()
                .map(product -> InventoryResponse.builder()
                        .skuCode(product.getSkuCode()) // Assuming your product entity has a skuCode field
                        .isInStock(product.getStockQuantity() > 0)
                        .build()
                ).toList();
    }

}
