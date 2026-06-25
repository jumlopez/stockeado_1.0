package com.stockeado.service;

import com.stockeado.entity.Category;
import com.stockeado.repository.CategoryRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CategoryService {

    private final CategoryRepository repository;

    public List<Category> getAllCategories() {
        return repository.findAll();
    }

    public Category getCategoryById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Category saveCategory(Category category) {
        return repository.save(category);
    }

    public Category updateCategory(Long id, Category category) {
        Category existingCategory = repository.findById(id).orElse(null);
        if (existingCategory != null) {
            existingCategory.setName(category.getName());
            existingCategory.setDescription(category.getDescription());
            return repository.save(existingCategory);
        }
        return null;
    }

    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }
}