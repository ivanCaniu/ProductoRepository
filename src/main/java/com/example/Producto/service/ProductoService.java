package com.example.Producto.service;

import com.example.Producto.model.Producto;
import com.example.Producto.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository productoRepository;


    public List<Producto> findAll(Boolean oferta) {
        if (oferta != null) {
            return productoRepository.findByOferta(oferta);
        }
        return productoRepository.findAll();
    }

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }



    public Optional<Producto> findById(Long id) {
        return productoRepository.findById(id);
    }


    public Producto save(Producto producto) {
        return productoRepository.save(producto);
    }

    public void deleteById(Long id) {
        productoRepository.deleteById(id);
    }
}
