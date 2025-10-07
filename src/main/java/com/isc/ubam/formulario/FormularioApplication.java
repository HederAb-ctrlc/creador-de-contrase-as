package com.isc.ubam.formulario;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class FormularioApplication {

	public static void main(String[] args) {
		SpringApplication.run(FormularioApplication.class, args);
	}
	@Bean
	public ServletRegistrationBean<MiServlet> miServletRegistration() {
        return new ServletRegistrationBean<>(new MiServlet(), "/hola");
}
	}
