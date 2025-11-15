package bank;

import java .sql.*;
public class connn {
    
    Connection connnection;
    Statement statement;
    public connn() {
        try {
           
            connnection = DriverManager.getConnection("jdbc:mysql://localhost:3306/banksystem", "root", "sneha@un10");
            statement = connnection.createStatement();
        } catch (Exception e) {
            e.printStackTrace();    

}
    }
}
