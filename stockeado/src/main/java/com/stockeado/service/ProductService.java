package com.stockeado.service;

import com.stockeado.entity.Category;
import com.stockeado.entity.Product;
import com.stockeado.entity.Supplier;
import com.stockeado.repository.CategoryRepository;
import com.stockeado.repository.ProductRepository;
import com.stockeado.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final SupplierRepository supplierRepository;

    public List<Product> getAllProducts() {
        return productRepository.findAll();
    }

    public Product getProductById(Long id) {
        return productRepository.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado con id: " + id));
    }

    public Product saveProduct(Product product) {
        // Verificar y asignar la Categoría
        Category category = categoryRepository.findById(product.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + product.getCategory().getId()));
        product.setCategory(category);

        // Verificar y asignar el Proveedor
        Supplier supplier = supplierRepository.findById(product.getSupplier().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con id: " + product.getSupplier().getId()));
        product.setSupplier(supplier);

        return productRepository.save(product);
    }

    public Product updateProduct(Long id, Product productDetails) {
        Product existingProduct = getProductById(id);

        // Verificar y asignar la Categoría
        Category category = categoryRepository.findById(productDetails.getCategory().getId())
                .orElseThrow(() -> new RuntimeException("Categoría no encontrada con id: " + productDetails.getCategory().getId()));

        // Verificar y asignar el Proveedor
        Supplier supplier = supplierRepository.findById(productDetails.getSupplier().getId())
                .orElseThrow(() -> new RuntimeException("Proveedor no encontrado con id: " + productDetails.getSupplier().getId()));

        existingProduct.setName(productDetails.getName());
        existingProduct.setDescription(productDetails.getDescription());
        existingProduct.setPrice(productDetails.getPrice());
        existingProduct.setStock(productDetails.getStock());
        existingProduct.setCategory(category);
        existingProduct.setSupplier(supplier);
        // ... (copiar otros campos si es necesario)

        return productRepository.save(existingProduct);
    }

    public void deleteProduct(Long id) {
        productRepository.deleteById(id);
    }
}