/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package modelo;

/**
 *
 * @author maquinadefuego
 */
public abstract class crud {
    public abstract void insertar(String nombre,String appaterno,String apmaterno,String edad,String genero,String telefono,String correo,String Localidad,String profesion ,String habilidades, String actitudes);
    public abstract void consultar();
    public abstract void actualizar(String nombre,String appaterno,String apmaterno,String edad,String genero,String telefono,String correo,String localidad,String profesion, String habilidades, String actitudes,int idPersona);
    public abstract void eliminar();
}
