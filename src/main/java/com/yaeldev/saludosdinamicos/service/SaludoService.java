package com.yaeldev.saludosdinamicos.service;



import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.springframework.stereotype.Service;

@Service
public class SaludoService {

	public String saludo(String nombre) {
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
		if(nombre == null || nombre.isBlank()) {
			return "Hola Invitado, bienvenido a Spring";
		}
		return "Hola " + nombre +", bienvenido a Spring" + "\nFecha: "+
				LocalDateTime.now().format(formatter);
	}
}
