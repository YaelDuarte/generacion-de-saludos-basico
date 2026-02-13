package com.yaeldev.saludosdinamicos.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.yaeldev.saludosdinamicos.service.SaludoService;

@Controller
@RequestMapping("/principal")
public class SaludoController {
	
	private SaludoService salServ;
	
	public SaludoController(SaludoService salServ) {
		this.salServ = salServ;
	}
	
	@GetMapping("/saludo")
	public String saludo(@RequestParam (required = false) String nombre, Model model) {
		model.addAttribute("mensaje", salServ.saludo(nombre).toUpperCase());
		return "saludo";
	}
}
