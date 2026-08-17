

<%@page import="Logica.Usuario"%>
<%@page import="java.util.List"%>
<%@page import="java.util.List"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Datos del cliente</title>
    </head>
    <body>
        <h1>Datos del cliente</h1
        <% List<Usuario> listaUsuarios=(List)request.getSession().getAttribute("listaUsuarios");
        int cont=0;
        for(Usuario usu:listaUsuarios){
        %>
        <p></p>
        
        <p><label>Id : <%=usu.getId()%></label></p>
        <p><label>Dni : <%=usu.getDni()%></label></p>
        <p><label>Nombre : <%=usu.getNombre()%></label></p>
        <p><label>Apellido : <%=usu.getApellido()%></label></p>
        <p><label>Telefono : <%=usu.getTelefono()%></label></p>
        <p>--------------------------------------------------------</p>
       <%cont =cont+1; %>
        <%}%>
        
        
        <a href="index.jsp">Volver al menu principal</a>
    </body>
</html>
