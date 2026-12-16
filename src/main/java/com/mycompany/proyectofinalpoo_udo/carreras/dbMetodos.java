/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.mycompany.proyectofinalpoo_udo.carreras;

import java.sql.ResultSet;

/**
 *
 * @author patri
 */
import java.sql.ResultSet;
public interface dbMetodos {
    public boolean abrir();
    public boolean cerrar();
    public int insertar(Object obj);
    public int actualizar(Object obj);
    public int habilitar(int id);
    public int deshabilitar (int id); 
    public Object buscarId(int id);
    public ResultSet buscarActivos();
    public ResultSet buscarNoActivos();
    public  int borrar(int id);
    public  Object buscar(String num);
    
}
