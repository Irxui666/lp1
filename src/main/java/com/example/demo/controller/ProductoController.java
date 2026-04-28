package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.demo.service.ProductoService;
import org.springframework.web.bind.annotation.GetMapping;



@Controller
@RequestMapping("/productos")
public class ProductoController {
	@Autowired
	private ProductoService productoService;
	
	
	@GetMapping
	public String listar(Model model) {
		model.addAttribute("lista", productoService.listar());
		return "productos";
	}

}
