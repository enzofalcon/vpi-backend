package com.VPI.VPI.Models;


import org.hibernate.annotations.GenericGenerator;
import org.springframework.context.annotation.Bean;

import javax.persistence.*;
import java.util.List;




@Entity
@Table(name = "usuarios")
public class UsuarioModel {

    @Id
    private String email;
    private String passWord;
    private String firstName;
    private String lastName;
    private boolean active;
    private Rol rol;





    public enum Rol {
        Cliente,Admin, Restaurant;
    }

    public UsuarioModel() {

    }
    //sin id xq es autogenerado
    public UsuarioModel(String firstName, String lastName, String email) {
         this.firstName = firstName;
         this.lastName = lastName;
         this.email = email;
    }
 


    @Column(name = "email_address", nullable = false)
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

    @Column(name = "first_name", nullable = false)
    public String getFirstName() {
        return firstName;
    }
    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }
 
    @Column(name = "last_name", nullable = false)
    public String getLastName() {
        return lastName;
    }
    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    @Column(name = "rol")
    @Enumerated(EnumType.STRING)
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

    //metodo que permite leer la info, se puede autogenerar click derecho.....
    @Override
    public String toString() {
        return "Usuario [email=" + email + ", firstName=" + firstName + "," +
                " lastName=" + lastName + ", rol=" +rol +"]";
    }
    
 
}