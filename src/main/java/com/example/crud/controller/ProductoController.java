package com.example.crud.controller;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.example.crud.entity.Producto;

import com.example.crud.service.ProductoService;

@Controller
public class ProductoController {

    private final ProductoService productoService;

    public ProductoController(ProductoService productoService) {
        this.productoService = productoService;
    }

    @GetMapping("/")
    public String listarProductos(
            Model model,
            @RequestParam(defaultValue = "") String buscar,
            @RequestParam(defaultValue = "0") int page) {

        Pageable pageable = PageRequest.of(page, 5);

        Page<Producto> productosPage;

        if (buscar.isEmpty()) {
            productosPage = productoService.listarPaginado(pageable);
        } else {
            productosPage = productoService.buscar(buscar, pageable);
        }

        model.addAttribute("productos", productosPage);
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", productosPage.getTotalPages());
        model.addAttribute("buscar", buscar);

        return "index";
    }

    @GetMapping("/nuevo")
    public String nuevoProducto(Model model) {

        model.addAttribute("producto", new Producto());

        return "formulario";
    }

    @PostMapping("/guardar")
    public String guardarProducto(@ModelAttribute Producto producto) {

        productoService.guardar(producto);

        return "redirect:/";
    }

    @GetMapping("/editar/{id}")
    public String editarProducto(@PathVariable Long id, Model model) {

        Producto producto = productoService.obtenerPorId(id);

        model.addAttribute("producto", producto);

        return "formulario";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminarProducto(@PathVariable Long id) {

        productoService.eliminar(id);

        return "redirect:/";
    }
}
