package com.stockeado.service;

import com.stockeado.entity.Supplier;
import com.stockeado.repository.SupplierRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class SupplierService {

    private final SupplierRepository repository;

    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    public Supplier getSupplierById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Supplier saveSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    public Supplier updateSupplier(Long id, Supplier supplier) {
        Supplier existingSupplier = repository.findById(id).orElse(null);
        if (existingSupplier != null) {
            existingSupplier.setName(supplier.getName());
            existingSupplier.setContactName(supplier.getContactName());
            existingSupplier.setPhone(supplier.getPhone());
            existingSupplier.setEmail(supplier.getEmail());
            return repository.save(existingSupplier);
        }
        return null;
    }

    public void deleteSupplier(Long id) {
        repository.deleteById(id);
    }
}