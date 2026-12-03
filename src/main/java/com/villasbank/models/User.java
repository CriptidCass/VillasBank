package com.villasbank.models;

public class User {
    private int id;
    private final String usuario, nombre, apellido, password, telefono, correo;
    private final Rol rol;

    public User(int id, String usuario, String nombre, String apellido, String password, String telefono, String correo, Rol rol){
        this.id = id;
        this.usuario = usuario;
        this.nombre = nombre;
        this.apellido = apellido;
        this.password = password;
        this.telefono = telefono;
        this.correo = correo; 
        this.rol = rol;
    }
    //rol lo declaramos en Rol.java, nos servirá para dividir un usuario y un admin, esto por medio de una condicional

    public int getId() {return id;}
    public void setId(int id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public String getNombre() { return nombre; }
    public String getApellido() { return apellido; }
    public String getPassword() { return password; }
    public String getTelefono() { return telefono; }
    public String getCorreo() { return correo; }
    public Rol getRol(){ return rol; } 
}
