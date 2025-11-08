                                                                                                                     /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controlador;

import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.sql.ResultSet;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.table.DefaultTableModel;
import modelo.conexionMasterr;
import modelo.conexionSlavee;
import modelo.crud;

/**
 *
 * @author lenovo
 */
public class operaBD extends crud{
    private conexionMasterr objConexionMaster;
    private conexionSlavee objConexionSlave;
    DefaultTableModel tablaModelo;

    public operaBD(conexionMasterr conexionMasterInstancia, conexionSlavee conexionSlaveeInstancia, DefaultTableModel tablaModelo) {
        this.objConexionMaster = conexionMasterInstancia;
        this.objConexionSlave = conexionSlaveeInstancia;
        this.tablaModelo = tablaModelo;
    }
    
    

    @Override
    public void insertar(String nombre,String appaterno,String apmaterno,String edad,String genero,String telefono,String correo,String localidad,String profesion, String habilidades, String actitudes ) {
        if(objConexionMaster ==null){
            System.err.println("No se puede Insertar: conexion master no inicializada. ");
            return;
        }    
        String sql = "select insertarPersona(?,?,?,?,?,?,?,?,?,?,?)";
        try {
            PreparedStatement ps = objConexionMaster.getConexion().prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, appaterno);
            ps.setString(3, apmaterno);
            ps.setString(4, edad);
            ps.setString(5, genero);
            ps.setString(6, telefono);
            ps.setString(7, correo);
            ps.setString(8, localidad);
            ps.setString(9, profesion);
            ps.setString(10, habilidades);
            ps.setString(11, actitudes);
            ps.execute();
            System.out.println("insercion realizada correctamente. ");
            ps.close();
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(operaBD.class.getName()).log(Level.SEVERE, null, ex);
        }
                
    }

    @Override
    public void consultar() {
        if(objConexionSlave== null){
            System.out.println("no se puede consultar: conexion slave no inicializada.");
            return;
        }
        String[] columnas = {"id", "nombre","habilidades","actitudes"};
        
        DefaultTableModel modelo = new DefaultTableModel(null,columnas);
        String sql = "select * from vpersona_habilidades";
        
        try {
            PreparedStatement ps = objConexionSlave.getConexion().prepareStatement(sql);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
            Object[] fila = {
                rs.getInt("id_persona"),
                rs.getString("nombre"),
                rs.getString("habilidades"),
                rs.getString("actitudes")
            };
            modelo.addRow(fila);
        }
        this.tablaModelo = modelo;
            System.out.println("consulta ejecutada correctamente. ");
        rs.close();
        ps.close();
        
        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(operaBD.class.getName()).log(Level.SEVERE, null, ex);
        }
        
        this.tablaModelo = modelo;
    }

    @Override
    public void actualizar(String nombre,String apPaterno,String apMaterno,String edad,String genero,String telefono,String correo,String localidad,String profesion, String habilidades, String actitudes ,int idPersona ) {
        if (objConexionMaster == null) {
            System.err.println("No se puede actualizar: conexión master no inicializada.");
            return;
        }
        String sql = "select actualizarPersona(?,?,?,?,?,?,?,?,?,?,?,?)";
        
        try {
            PreparedStatement ps = objConexionMaster.getConexion().prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apPaterno);
            ps.setString(3, apMaterno);
            ps.setString(4, edad);
            ps.setString(5, genero);
            ps.setString(6, telefono);
            ps.setString(7, correo);
            ps.setString(8, localidad);
            ps.setString(9, profesion);
            ps.setString(10, habilidades);
            ps.setString(11, actitudes);
            ps.setInt(12, idPersona);
            ps.execute();
            ps.close();
        } catch (SQLException ex) {
            System.getLogger(operaBD.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(operaBD.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    @Override
    public void eliminar() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void consultarSeleccionados() throws ClassNotFoundException{
        if (objConexionSlave == null) {
            System.err.println("No se puede consultar: conexión slave no inicializada.");
            return;
        }
        String[] columnas = {"id", "nombre", "habilidades", "actitudes"};
    DefaultTableModel modelo = new DefaultTableModel(null, columnas);
    
    // CONSULTA MUY SIMPLE
    String sql = "select * from vaspirantes_seleccionados";
        try {
            PreparedStatement ps = objConexionSlave.getConexion().prepareStatement(sql);
             ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            Object[] fila = {
                rs.getInt("id_persona"),
                rs.getString("nombre"),
                rs.getString("habilidades"),
                rs.getString("actitudes")
            };
            modelo.addRow(fila);
        }
        
        rs.close();
        ps.close();
        System.out.println("CONSULTA: Aspirantes seleccionados cargados.");
        } catch (SQLException ex) {
            System.getLogger(operaBD.class.getName()).log(System.Logger.Level.ERROR, (String) null, ex);
        }
        
        this.tablaModelo = modelo;
    }
    
    public boolean existePersona(int id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT 1 FROM persona WHERE id = ?";
        PreparedStatement ps = objConexionMaster.getConexion().prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        boolean found = rs.next();
        rs.close();
        ps.close();
        return found;
    }
    
    /*
    public String[] obtenerPersonaPorId(int id) throws SQLException, ClassNotFoundException {
        String sql = "SELECT nombre, appaterno, apmaterno, edad, genero, telefono, correo, localidad, profesion FROM persona WHERE id = ?";
        PreparedStatement ps = objConexionMaster.getConexion().prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        String[] datos = null;
        if (rs.next()) {
            datos = new String[11];
            datos[0] = rs.getString("nombre");
            datos[1] = rs.getString("appaterno");
            datos[2] = rs.getString("apmaterno");
            datos[3] = rs.getString("edad");
            datos[4] = rs.getString("genero");
            datos[5] = rs.getString("telefono");
            datos[6] = rs.getString("correo");
            datos[7] = rs.getString("localidad");
            datos[8] = rs.getString("profesion");
          
        }
        rs.close();
        ps.close();
        return datos;
    }
    */
    public DefaultTableModel getTablaModelo() {
        return tablaModelo;
    }
}
