package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.logging.Level;
import java.util.logging.Logger;
import vista.LoginFrame;
import vista.vistaConsulta;


public class controladorVistaConsulta implements ActionListener {

    vistaConsulta objConsulta;
    LoginFrame objVista;
    operaBD objOperaciones;
    
    public controladorVistaConsulta(vistaConsulta objConsulta, LoginFrame vista, operaBD operaciones){
     this.objConsulta = objConsulta;
     this.objVista = vista;
     this.objOperaciones = operaciones;      
     this.objConsulta.btmRegresar.addActionListener(this);
     this.objConsulta.btnSelecciones.addActionListener(this);
     this.objConsulta.btnVerAspirante1.addActionListener(this);
    }
    @Override
    public void actionPerformed(ActionEvent ae) {
        if(ae.getSource() == objConsulta.btnVerAspirante1){
            //objOperaciones = new operaBD();
            objOperaciones.consultar();
            objConsulta.tblMostrar.setModel(objOperaciones.getTablaModelo());
            
        }
        
        if(ae.getSource() == objConsulta.btnSelecciones){
            try {
                // objOperaciones = new operacBD();
                objOperaciones.consultarSeleccionados();
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(controladorVistaConsulta.class.getName()).log(Level.SEVERE, null, ex);
            }
            objConsulta.tblMostrar.setModel(objOperaciones.getTablaModelo());
        }
        
        if(ae.getSource() == objConsulta.btmRegresar){
            objConsulta.setVisible(false);
            objVista.setVisible(true);
        }
        
    }
    
}
