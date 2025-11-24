/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.uv.tcswpractica04;

import java.io.Serializable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;


@Entity
@Table(name = "empleados3")
public class Empleado implements Serializable{
    
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "empleados3_clave_seq")
    @SequenceGenerator(name = "empleados3_clave_seq", 
            sequenceName = "empleados3_clave_seq", 
            initialValue = 1,
            allocationSize = 1)
    @Column
    private long clave;
    
    @Column
    private String direccion;
    
    @Column
    private String nombre;
        
    @Column
    private String telefono;
    
    //cascade ALL se actualiza todo lo q este referenziado y se borra todo sin necesidad de paserle eso
    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "departamento_id",nullable = true)
    private Departamento departamento;
    

    public Departamento getDepartamento() {
        return departamento;
    }

    public void setDepartamento(Departamento departamento) {
        this.departamento = departamento;
    }
    
    public long getClave() {
        return clave;
    }

    public void setClave(long clave) {
        this.clave = clave;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }
    
    
}
