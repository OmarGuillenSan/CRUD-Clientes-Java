
package Logica;

import java.util.List;
import persistencia.ControladoraPersistencia;


public class Controladora {
    ControladoraPersistencia controlPersis=new ControladoraPersistencia();

    public void crearUsuario(Usuario usu) {

          controlPersis.crearUsuario(usu);
    }

    public List<Usuario> traerUsuario() {
 return controlPersis.traerUsuario();
         
         }

    public void eliminarUsuario(int id_elim) {
        controlPersis.eliminarUsuario(id_elim);
    }

    public Usuario traerUsuarios(int id_editar) {
        return controlPersis.traerUsuarios(id_editar);
    }

    public void editarUsuario(Usuario usu) {
        controlPersis.editarUsuario(usu);
        }
    
}
