package com.isc.ubam.formulario;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet(name = "miServlet" , urlPatterns = "/hola")
public class MiServlet extends HttpServlet {
	
	public MiServlet() {
		
	}
	@Override
	protected void doGet(HttpServletRequest req,HttpServletResponse resp)
	     throws ServletException,IOException{
		
		
		String nombre =req.getParameter("nombre");
		String apellido =req.getParameter("apellido");
		String fecha =req.getParameter("fecha");
		
		
		String nomb = nombre.substring(0,2);
		String apell = apellido.substring(apellido.length()-2);
		String fech1 = fecha.substring(2,4);
		String fech2 = fecha.substring(5,7);
		String fech3 = fecha.substring(8,10);
		resp.setContentType("text/html;charset=UTF-8");
		PrintWriter writer= resp.getWriter();
		writer.print("<h1> Clave: " + nomb + apell + fech1 + fech2 + fech3 );
		
		
	}
	

}
