package controlador;

//import java.sql.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JOptionPane;
import vista.LoginFrame;
import vista.VistaRegistrPersona;
import java.sql.SQLException;

public class controladorVistaPersona implements ActionListener {

    VistaRegistrPersona objRegistro;
    operaBD objOperaciones;
    LoginFrame objVista;

    public controladorVistaPersona(VistaRegistrPersona objRegistro, operaBD operaciones, LoginFrame vistaPrincipal) {
        this.objRegistro = objRegistro;
        this.objOperaciones = operaciones;
        this.objVista = vistaPrincipal;

        this.objRegistro.btnRegistrar.addActionListener(this);
        this.objRegistro.btnActualizar.addActionListener(this);

    }

    @Override
    public void actionPerformed(ActionEvent ae) {
        if (ae.getSource() == objRegistro.btnRegistrar) {

            String nombre = objRegistro.txtNombre.getText();
            String apPaterno = objRegistro.txtApPaterno.getText();
            String apMaterno = objRegistro.txtApMaterno.getText();
            String edad = objRegistro.txtEdad.getText();
            String genero = objRegistro.txtGenero.getText();
            String telefono = objRegistro.txtTelefono.getText();
            String correo = objRegistro.txtCorreo.getText();
            String localidad = objRegistro.txtLocalidad.getText();
            String profesion = objRegistro.txtProfesion.getText();

            String habilidades = objRegistro.txaHabilidades.getText();
            String actitudes = objRegistro.txaActitudes.getText();

            if (objOperaciones == null) {
                JOptionPane.showMessageDialog(objRegistro, "Error interno: operaciones no inicializadas.");
                return;
            }

            objOperaciones.insertar(nombre, apPaterno, apMaterno, edad, genero, telefono, correo, localidad, profesion, habilidades, actitudes);

            JOptionPane.showMessageDialog(objRegistro, "Registro procesado.");
            objRegistro.setVisible(false);
            objVista.setVisible(true);
        }

        if (ae.getSource() == objRegistro.btnActualizar) {

            String nombre = objRegistro.txtNombre.getText();
            String apPaterno = objRegistro.txtApPaterno.getText();
            String apMaterno = objRegistro.txtApMaterno.getText();
            String edad = objRegistro.txtEdad.getText();
            String genero = objRegistro.txtGenero.getText();
            String telefono = objRegistro.txtTelefono.getText();
            String correo = objRegistro.txtCorreo.getText();
            String localidad = objRegistro.txtLocalidad.getText();
            String profesion = objRegistro.txtProfesion.getText();
            String habilidades = objRegistro.txaHabilidades.getText();
            String actitudes = objRegistro.txaActitudes.getText();

            String idStr = JOptionPane.showInputDialog(objRegistro, "Ingrese el ID de la persona a actualizar:");
            if (idStr == null || idStr.trim().isEmpty()) {
                // usuario canceló o dejó vacío
                return;
            }

            int idPersona;
            try {
                idPersona = Integer.parseInt(idStr.trim());
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(objRegistro, "El ID debe ser un número válido.");
                return;
            }

            try {
                // 2) preguntar a operaBD si existe
                boolean existe = objOperaciones.existePersona(idPersona);
                if (!existe) {
                    JOptionPane.showMessageDialog(objRegistro, "No se encontró una persona con el ID: " + idPersona);
                    return;
                }

                // 3) obtener datos actuales de la BD y rellenar formulario (opcional pero útil)
                // 4) confirmar si desea actualizar con los valores actuales del formulario
                int resp = JOptionPane.showConfirmDialog(objRegistro, "Se encontró el registro. ¿Desea actualizar con los valores actuales del formulario?", "Confirmar actualización", JOptionPane.YES_NO_OPTION);
                if (resp != JOptionPane.YES_OPTION) {
                    return;
                }

                // 5) tomar valores del formulario (posibles cambios del usuario) y llamar a operaBD.actualizar
                objOperaciones.actualizar(nombre, apPaterno, apMaterno, edad, genero, telefono, correo, localidad, profesion, habilidades, actitudes, idPersona);

                JOptionPane.showMessageDialog(objRegistro, "Registro actualizado correctamente.");
            } catch (NumberFormatException nfe) {
                JOptionPane.showMessageDialog(objRegistro, "ID inválido.");
            } catch (SQLException sqle) {
                JOptionPane.showMessageDialog(objRegistro, "Error en la consulta: " + sqle.getMessage());
            } catch (ClassNotFoundException cnfe) {
                JOptionPane.showMessageDialog(objRegistro, "Error de conexión: " + cnfe.getMessage());
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(objRegistro, "Error inesperado: " + ex.getMessage());
            }
        }
    }

}

// objVista;
/*public controladorVistaPersona(VistaRegistrPersona objVista){
      this.objVista = objVista;*/
 /*public boolean insertarPersona (Persona persona){
        Connection conn = null;
        PreparedStatement ps = null;
        
        String sql = "insert into persona (nombre, appaterno, apmaterno,edad,genero,telefono,correo,localidad,profesion)" + "VALUES (?,?,?,?,?,?,?,?,?)";
        
        
    }*/
//}
