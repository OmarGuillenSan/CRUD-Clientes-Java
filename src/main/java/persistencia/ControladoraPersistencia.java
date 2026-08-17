
package persistencia;

import Logica.Usuario;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import persistencia.exceptions.NonexistentEntityException;


public class ControladoraPersistencia {
     UsuarioJpaController usuJPA=new UsuarioJpaController();

    public void crearUsuario(Usuario usu) {
        usuJPA.create(usu);

    }

    public List<Usuario> traerUsuario() {
        return usuJPA.findUsuarioEntities();
    }

    public void eliminarUsuario(int id_elim) {
         try {
             usuJPA.destroy(id_elim);
         } catch (NonexistentEntityException ex) {
             Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
         }
    }

    public Usuario traerUsuarios(int id_editar) {
        return usuJPA.findUsuario(id_editar);
    }

    public void editarUsuario(Usuario usu) {
         try {
             usuJPA.edit(usu);
         } catch (Exception ex) {
             Logger.getLogger(ControladoraPersistencia.class.getName()).log(Level.SEVERE, null, ex);
         }
    }
     
}
