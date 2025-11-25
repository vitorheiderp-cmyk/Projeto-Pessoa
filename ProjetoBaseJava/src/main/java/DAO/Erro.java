/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import java.sql.SQLException;

/**
 *
 * @author vitor
 */
public class Erro extends Exception{
    public Erro(String msg){
      super(msg);
    
    }
    
    public void sela(SQLException e){
        System.out.println("algo de errado na hora de salvar " + e);
    }
}
