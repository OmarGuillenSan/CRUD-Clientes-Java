
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Datos del Cliente</title>
    </head>
    <body>

        <h1>Datos de los clientes</h1>
        <form action="SvUsuarios" method="post">
            <p>Ingresar los datos del usuario</p>
            <p><label>DNI : </label><input type="text" name="dni"></p>
            <p><label>Nombre: </label><input type="text" name="nombre"></p>
            <p><label>Apellido: </label><input type="text" name="apellido"></p>
            <p><label>Telefono: </label><input type="text" name="telefono"></p>
            
            <button type="submit"> Enviar </button>
        </form>
        
            <h1>Veer Datos de los clientes</h1>
        <form action="SvUsuarios" method="GET">
            <p>Si desea veer los datos dar click porfavor</p>                
            <button type="submit"> Veer Datos </button>
        </form>
        
             <h1>Eliminar Dato de cliente</h1>
        <form action="SvEliminar" method="POST">
            <p>Si desea eliminar digite el id correspondiente</p>   
            <p><label>Id :</label> <input type="text" name="id_eliminar"></p>
            <button type="submit"> Eliminar </button>
        </form>
             
             <h1>Editar Dato de cliente</h1>
        <form action="SvEditar" method="GET">
            <p>Si desea editar digite el id correspondiente</p>   
            <p><label>Id :</label> <input type="text" name="id_editar"></p>
            <button type="submit"> Editar </button>
        </form>
      </body>
</html>
