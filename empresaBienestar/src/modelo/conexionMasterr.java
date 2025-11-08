/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.DriverManager;

/**
 *
 * @author lenovo
 */
public class conexionMasterr {
    
    private String user;
    private String ip;
    private String dataBase;
    private String port;
    private String password;
    
    private Connection conexion;
    private boolean conectado = false;
    
    

    public conexionMasterr(String user, String ip, String dataBase, String port, String password) {
        this.user = user;
        this.ip = ip;
        this.dataBase = dataBase;
        this.port = port;
        this.password = password;
    }
    
    public Connection getConexion() throws SQLException, ClassNotFoundException{
        if(conexion == null || !conectado){
            conectar();
        }
        return conexion;
    }
    
    
    public void conectar() throws SQLException, ClassNotFoundException{
        if(conexion == null || conexion.isClosed()){
            Class.forName("org.postgresql.Driver");
            String url = "jdbc:postgresql://"+ ip + ":" + port +"/" + dataBase;
            conexion = DriverManager.getConnection(url,user,password);
            conectado = true;
            System.out.println("Conexion Administrador establecido"+ dataBase);
        }
    }
    
    public void cerrarConexion() throws SQLException{
        if(conexion != null){
            conexion.close();
            conectado = false;
            System.out.println("conexion con "+ dataBase+"cerrada");
        }
    }
    
    public boolean isConectado(){
        return conectado;
    }
    
}
