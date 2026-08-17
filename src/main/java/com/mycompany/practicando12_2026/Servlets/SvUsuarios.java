
package com.mycompany.practicando12_2026.Servlets;

import Logica.Controladora;
import Logica.Usuario;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


@WebServlet(name = "SvUsuarios", urlPatterns = {"/SvUsuarios"})
public class SvUsuarios extends HttpServlet {

    Controladora control=new Controladora();
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
    }

   
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        List<Usuario> listaUsuarios=new ArrayList<>();
        listaUsuarios=control.traerUsuario();
      
        HttpSession misesion=request.getSession();
        misesion.setAttribute("listaUsuarios", listaUsuarios);
        response.sendRedirect("Mostrar.jsp");
                

    }

    
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

            String Dni=request.getParameter("dni");
            String Nombre=request.getParameter("nombre");
            String Apellido=request.getParameter("apellido");
            String Telefono=request.getParameter("telefono");
             
            Usuario usu=new Usuario();
       
         usu.setDni(Dni);
         usu.setNombre(Nombre);
         usu.setApellido(Apellido);
         usu.setTelefono(Telefono);
         control.crearUsuario(usu);
         response.sendRedirect("index.jsp");
         
         
            
     
    }

   
    @Override
    public String getServletInfo() {
        return "Short description";
    }

}
