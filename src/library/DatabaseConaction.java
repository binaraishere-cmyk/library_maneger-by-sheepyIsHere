package library;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;



public class DatabaseConaction
{
    
    
    
    
    
    public static void main(String args[])
    {
    
        String url = "jdbc:mysql://localhost:3306/library_system";
        String username = "root";
        String password = "";
        
        
        String sql = "SELECT * FROM users;";
        
        
        try
        {
            
        Connection connection = DriverManager.getConnection(url, username, password);
        
        PreparedStatement statement = connection.prepareStatement(sql);
        ResultSet result = statement.executeQuery();
        
        if(result.next())
        {
           System.out.println(result.getString("username"));
        }
        
        }
        catch(Exception e){
        System.out.println(e.getMessage());
                
        }
        
    }  
    
    
    public boolean login(String username, String password) 
    {
        
         String url = "jdbc:mysql://localhost:3306/library_system";
         String databaseUsername = "root";
         String databasePassword = "";
     
        
        try{ 
            
        String sql = "SELECT * FROM users WHERE username = ? AND password = ?;";
         
         Connection connection = DriverManager.getConnection
           (
               url,
               databaseUsername,
               databasePassword
           );
         
         PreparedStatement statement = connection.prepareStatement(sql);
         
          statement.setString(1, username);
        statement.setString(2, password);

        ResultSet result = statement.executeQuery();
        
        if(result.next()){
        return true;
        }
        else
        {
        return false;    
        }
        
        }
        catch(Exception e){
        System.out.println(e.getMessage());
        }
        
        
   
    
     return false;
    }   
    
    
}
