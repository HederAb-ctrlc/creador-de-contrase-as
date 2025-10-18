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
		
		
		int[] numeros = new int[5];
        for (int i = 0; i < 5; i++) {
            String param = req.getParameter("num" + (i + 1));
            numeros[i] = Integer.parseInt(param);
        }

        
        Numeros ordenador = new Numeros();
        int[] ordenados = ordenador.ordenar(numeros);

       
        resp.setContentType("text/html;charset=UTF-8");
        PrintWriter out = resp.getWriter();

        out.println("<html><body>");
        out.println("<h2>Números ordenados:</h2>");
        out.println("<p>");
        for (int n : ordenados) {
            out.print(n + " ");
        }
        out.println("</p>");
        out.println("</body></html>");
    }
}
		
	}
	

}
