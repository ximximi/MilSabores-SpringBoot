package com.milsabores.backend.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.milsabores.backend.model.Producto;
import com.milsabores.backend.repository.ProductoRepository;



@RestController
@RequestMapping("/productos")
@CrossOrigin(origins= "http://localhost:5173")
public class ProductoController {
    @Autowired
    private ProductoRepository productoRepository;
    @GetMapping
    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }
    @GetMapping("/{id}")
    public Producto getProductoById(@PathVariable Long id) {
        return productoRepository.findById(id).orElse(null);
    }
    @PostMapping
    public Producto createProducto(@RequestBody Producto producto) {        
        return productoRepository.save(producto);
    }
    
    
}
