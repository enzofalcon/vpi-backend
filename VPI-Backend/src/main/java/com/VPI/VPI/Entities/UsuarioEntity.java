package com.VPI.VPI.Entities;


import javax.persistence.*;


@Entity
@Table(name = "usuarios")
public class UsuarioEntity {

    @Id
    private String email;
    private String passWord;
    private String nombre;
    private String apellido;
    private boolean active;
    private Rol rol;
    private String tokenPassWord;





    public enum Rol {
        Cliente,Admin, Restaurant;
    }

    public UsuarioEntity() {

    }
    //sin id xq es autogenerado
    public UsuarioEntity(String nombre, String apellido, String email) {
         this.nombre = nombre;
         this.apellido = apellido;
         this.email = email;
    }
 


    @Column(name = "email", nullable = false)
    public String getEmail() {
        return email;
    }

    @Column(name = "password", nullable = false)
    public String getPassWord() {
        return passWord;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPassWord(String passWord) {
        this.passWord = passWord;
    }

    @Column(name = "nombre", nullable = false)
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
 
    @Column(name = "apellido", nullable = false)
    public String getApellido() {
        return apellido;
    }
    public void setApellido(String apellido) {
        this.apellido = apellido;
    }

    @Column(name = "rol")
    //@Enumerated(EnumType.STRING)
    public Rol getRol() {
        return rol;
    }

    public void setRol(Rol rol) {
        this.rol = rol;
    }

    @Column(name = "active")
    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Column(name = "tokenPass")
    public String getTokenPassWord() {
        return tokenPassWord;
    }

    public void setTokenPassWord(String tokenPassWord) {
        this.tokenPassWord = tokenPassWord;
    }

    @Override
    public String toString() {
        return "Usuario [email=" + email + ", nombre=" + nombre + "," +
                " lastName=" + apellido + ", rol=" +rol +"]";
    }
    
 
}