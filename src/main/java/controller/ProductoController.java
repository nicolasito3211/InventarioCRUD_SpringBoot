package com.nicolas.inventariocrud_springboot.controller;

import com.nicolas.inventariocrud_springboot.model.Producto;
import com.nicolas.inventariocrud_springboot.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class ProductoController {

    @Autowired
    private ProductoRepository productoRepository;

    // Mostrar todos los productos
    @GetMapping("/")
    public String index(Model model) {
        List<Producto> productos = productoRepository.findAll();
        model.addAttribute("productos", productos);
        return "index";
    }

    // Formulario para agregar producto
    @GetMapping("/agregar")
    public String mostrarFormularioAgregar(Model model) {
        model.addAttribute("producto", new Producto());
        return "agregarProducto";
    }

    // Guardar producto
    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto) {
        productoRepository.save(producto);
        return "redirect:/exito";
    }

    // Página de éxito
    @GetMapping("/exito")
    public String exito() {
        return "exito";
    }

    // Página de error
    @GetMapping("/error")
    public String error() {
        return "error";
    }
}
