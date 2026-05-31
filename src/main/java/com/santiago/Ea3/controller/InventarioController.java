package com.santiago.Ea3.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/inventarios")
public class InventarioController {

    @GetMapping
    public List<String> listarInventarios() {
        return Arrays.asList("Laptop HP - Sala 1", "Videobeam Sony - Bloque B", "PC de Torre - Laboratorio 3");
    }

    @PostMapping
    public String crearInventario(@RequestBody String nuevoItem) {
        return "Inventario creado exitosamente por el Administrador.";
    }
}