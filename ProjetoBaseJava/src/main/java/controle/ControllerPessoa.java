/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controle;

import DAO.Erro;
import DAO.PessoaDAO;
import DTO.PessoaDTO;
import java.sql.SQLException;
import java.util.ArrayList;

/**
 *
 * @author vitor
 */
public class ControllerPessoa {
    private ArrayList<PessoaDTO> pe; 
    private PessoaDAO p = new PessoaDAO();
    
    public void inseri(PessoaDTO pe){
    
        try{p.inserir(pe);
        }catch(Erro e){
            System.out.println("erro ao enserir: "+ e.getMessage());
        }
    }
    
    public ArrayList<PessoaDTO> consulta(){
       
        
       pe = p.consulta();
       return pe;
    }
    
    public boolean editar(PessoaDTO pe){
      
       try{
           p.editar(pe);
           return true;
       }catch (Erro e){
         System.out.println("erro ao editar : " + e.getMessage());
         return false;
       }
     
    }
    
    public boolean deletar(int id){
      
        try{
          p.delete(id);
          return true;
        }catch(Erro e){
            System.out.println("erro ao deletar: " + e.getMessage());
             return false;
        }
     
    
    }
}
