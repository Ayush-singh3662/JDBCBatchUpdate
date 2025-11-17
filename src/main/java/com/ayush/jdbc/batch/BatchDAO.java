package com.ayush.jdbc.batch;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class BatchDAO {
    public static void main(String[] args) {
        String url = "jdbc:mysql://localhost:3306/mydb";
        String userName = "root";
        String password = "Ayush@3662";
        try(Connection con = DriverManager.getConnection(url, userName, password);
            Statement st = con.createStatement();) {
            st.addBatch("insert into account values(1, 'Singh', 'Raghav', 15000);");
            st.addBatch("insert into account values(2, 'Singh', 'Sohan', 1738);");
            int[] executeBatch = st.executeBatch();
            for(int x : executeBatch) {
                System.out.println(x);
            }
        } catch(SQLException e) {
            e.printStackTrace();
        }
    }
}
