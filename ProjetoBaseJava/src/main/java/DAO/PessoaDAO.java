/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;
import DTO.PessoaDTO;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import javax.swing.JOptionPane;
/**
 *
 * @author vitor
 */
public class PessoaDAO {
    private ArrayList<PessoaDTO> pe = new ArrayList<>();
    
    public void inserir(PessoaDTO p) throws Erro{
    
        String sql = "INSERT INTO pessoa (nome, idade) values (?,?)";
        
      try(Connection conn = Conexao.getConnection();
          PreparedStatement ps = conn.prepareStatement(sql)){
          ps.setString(1, p.getNome());
          ps.setInt(2, p.getIdade());
          
          ps.executeUpdate();
          
      }catch(SQLException e){
          throw new Erro("nao salvou :" + e.getMessage());
          
      }
      
    }
    
    public ArrayList<PessoaDTO> consulta(){
     String sql = "SELECT *  FROM pessoa";
    
     try(Connection conn = Conexao.getConnection();
        
         PreparedStatement ps = conn.prepareStatement(sql)){
     
         ResultSet rs = ps.executeQuery();
         
         while(rs.next()){ 
             
         PessoaDTO pess = new PessoaDTO();
         pess.setId(rs.getInt("id"));
         pess.setNome(rs.getString("nome"));
         pess.setIdade(rs.getInt("idade"));
         
        
        pe.add(pess);
         }
           return pe;
       
     }catch(SQLException e){
         System.out.println("eu n sei: "+e.getMessage());
        JOptionPane.showMessageDialog(null, "n~~ao salvou");
     }
        return null;
    
    }
    
    public void editar(PessoaDTO p) throws Erro{
      String sql = "UPDATE pessoa SET nome = ?, idade = ? WHERE id = ?";
       
        try(Connection conn = Conexao.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)){
            
            ps.setString(1, p.getNome());
            ps.setInt(2, p.getIdade());
            ps.setInt(3, p.getId());
            ps.executeUpdate();
          
        }catch(SQLException e){
            e.printStackTrace();
           throw new Erro("erro ao editar no dao, " + e.getMessage());
           
        }
    
    }
    public void delete(int id) throws Erro{
      String sql="DELETE FROM pessoa WHERE id = ?";
      
      try(Connection conn = Conexao.getConnection();
           PreparedStatement ps = conn.prepareStatement(sql)){
      
         ps.setInt(1, id);
         
         ps.executeUpdate();
      
      }catch(SQLException e){
        e.printStackTrace();
        throw new Erro("erro ao deleta, dao: " + e.getMessage());
      }
    
    
    
    }
}
