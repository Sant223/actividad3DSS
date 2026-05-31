/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.santiago.Ea3.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/marcas")
public class MarcaController {

    @GetMapping
    public List<String> listarMarcas() {
        return Arrays.asList("Lenovo", "Dell", "Apple");
    }
}
