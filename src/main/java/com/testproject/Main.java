package com.testproject;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection("jdbc:mysql://localhost:3306/test", "root", "");
            IO.println("Connected to Database");
        } catch (Exception e) {
            e.printStackTrace();
        }
        return conn;
    }


        static void main () {
            Main main = new Main();
            Connection conn = main.getConnection();

            try {
                conn.close();
            } catch (Exception e) {
                e.printStackTrace();
            }

        }
    }


//from application point of view ( Life cycle )
// 1. Connection
// 2. Statement
// 3. ResultSet (Depending on statement only for Select Statement)

// 4. Processing

// 5. Closing


