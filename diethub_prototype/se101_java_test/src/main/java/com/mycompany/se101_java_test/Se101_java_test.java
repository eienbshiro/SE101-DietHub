package com.mycompany.se101_java_test;

import java.sql.*;
import sql_Test.sql;

public class Se101_java_test {

    public static void main(String[] args) throws SQLException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        sql test = new sql();
        test.dbconn();
        
        test.show_data("Male", "Moderately Active", "Omnivore", "Weight Gain", 25, 180, 80);
    }
}
