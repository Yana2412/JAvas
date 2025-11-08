/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import modelo.conexionMasterr;
import modelo.conexionSlavee;
import vista.LoginFrame;
import vista.VistaRegistrPersona;
import vista.vistaConsulta;

/**
 *
 * @author vboxuser
 */
public class controladorVistaPrincipal implements ActionListener {

    VistaRegistrPersona objRegistro;
    vistaConsulta objConsulta;
    LoginFrame objVista;
    conexionMasterr objMaster;
    conexionSlavee objSlave;

    public controladorVistaPrincipal(LoginFrame objVista) {
        this.objVista = objVista;

        objMaster = new conexionMasterr("usrep", "10.208.115.221", "bienestar", "5432", "usrep");
        objSlave = new conexionSlavee("usrep", "10.208.115.25", "bienestar", "5432", "usrep");
        //objSlave = new conexionSlavee("postgres", "10.168.0.13", "bienestar", "5432", "julio");
        
        this.objVista.btnAdmin.addActionListener(this);
        this.objVista.btnEmpresa.addActionListener(this);
    }

    @Override
    public void actionPerformed(ActionEvent ae) {

        if (ae.getSource() == objVista.btnAdmin) {

            try {
                objMaster.getConexion();

                operaBD operaciones = new operaBD(objMaster, objSlave, null);

                objRegistro = new VistaRegistrPersona();
                objVista.setVisible(false);
                objRegistro.setVisible(true);

                controladorVistaPersona ctrlPersona = new controladorVistaPersona(objRegistro, operaciones, objVista);
               
            } catch (SQLException ex) {
                Logger.getLogger(controladorVistaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            } catch (ClassNotFoundException ex) {
                Logger.getLogger(controladorVistaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
        if (ae.getSource() == objVista.btnEmpresa) {

            try {
                objSlave.getConexion();
               
                
                operaBD operaciones = new operaBD(objMaster, objSlave, null);
                
                objConsulta = new vistaConsulta();
                objVista.setVisible(false);
                objConsulta.setVisible(true);
                controladorVistaConsulta ctrlConsulta = new controladorVistaConsulta(objConsulta, objVista, operaciones);
                
            } catch (SQLException | ClassNotFoundException ex) {
                Logger.getLogger(controladorVistaPrincipal.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
    }

}
