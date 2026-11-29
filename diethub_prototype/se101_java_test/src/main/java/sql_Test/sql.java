package sql_Test;

import java.sql.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class sql implements DBOperation {
    Connection con;
    Statement stmt;
    ResultSet rs;
    String dbuname="root";
    String dbpass="";
    
    public void dbconn() throws SQLException, ClassNotFoundException, IllegalAccessException, InstantiationException {
        Class.forName("com.mysql.cj.jdbc.Driver").newInstance();
        this.con = DriverManager.getConnection(
                "jdbc:mysql://localhost:3306/csv test?zeroDateTimeBehavior=CONVERT_TO_NULL",
                this.dbuname,
                this.dbpass
        );
    }

    @Override
    public void show_data(
            String Gender, 
            String ActivityLevel, 
            String DietaryPreference, 
            String Disease,
            int ages, 
            int height, 
            int weight) {

        String query = "SELECT * FROM food_and_nutrition_new " +
                       "WHERE Gender = ? AND ActivityLevel = ? AND DietaryPreference = ? " +
                       "AND FIND_IN_SET(Disease, ?) > 0 " + // Updated to handle multiple diseases
                       "AND Ages = ? AND Height = ? AND Weight = ?";

        try (PreparedStatement pstmt = this.con.prepareStatement(query)) {
            pstmt.setString(1, Gender);
            pstmt.setString(2, ActivityLevel);
            pstmt.setString(3, DietaryPreference);
            pstmt.setString(4, Disease); // Pass the comma-separated diseases
            pstmt.setInt(5, ages);
            pstmt.setInt(6, height);
            pstmt.setInt(7, weight);

            ResultSet rs = pstmt.executeQuery();

            boolean dataFound = false;

            // Initialize the meal categories
            StringBuilder breakfastSuggestions = new StringBuilder();
            StringBuilder lunchSuggestions = new StringBuilder();
            StringBuilder dinnerSuggestions = new StringBuilder();
            StringBuilder snackSuggestions = new StringBuilder();

            // Collect and group the meal suggestions
            while (rs.next()) {
                dataFound = true;
                breakfastSuggestions.append(rs.getString("BreakfastSuggestion")).append("\n");
                lunchSuggestions.append(rs.getString("LunchSuggestion")).append("\n");
                dinnerSuggestions.append(rs.getString("DinnerSuggestion")).append("\n");
                snackSuggestions.append(rs.getString("SnackSuggestion")).append("\n");
            }

            if (dataFound) {
                // Display grouped results
                System.out.println("-----------");
                System.out.println("Breakfast Suggestions:");
                System.out.println(breakfastSuggestions.length() > 0 ? breakfastSuggestions.toString() : "No suggestions available.");

                System.out.println("-----------");
                System.out.println("Lunch Suggestions:");
                System.out.println(lunchSuggestions.length() > 0 ? lunchSuggestions.toString() : "No suggestions available.");

                System.out.println("-----------");
                System.out.println("Dinner Suggestions:");
                System.out.println(dinnerSuggestions.length() > 0 ? dinnerSuggestions.toString() : "No suggestions available.");

                System.out.println("-----------");
                System.out.println("Snack Suggestions:");
                System.out.println(snackSuggestions.length() > 0 ? snackSuggestions.toString() : "No suggestions available.");
            } else {
                System.out.println("Data not found!");
            }

        } catch (SQLException ex) {
            Logger.getLogger(sql.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    public ResultSet get_data(String Gender, String ActivityLevel, String DietaryPreference,
                          String Disease, int ages, int height, int weight) throws SQLException {
        String query = "SELECT * FROM food_and_nutrition_new " +
                       "WHERE Gender = ? AND ActivityLevel = ? AND DietaryPreference = ? " +
                       "AND FIND_IN_SET(Disease, ?) > 0 " + // for multiple ideas
                       "AND Ages = ? AND Height = ? AND Weight = ?";

        PreparedStatement pstmt = this.con.prepareStatement(query);
        pstmt.setString(1, Gender);
        pstmt.setString(2, ActivityLevel);
        pstmt.setString(3, DietaryPreference);
        pstmt.setString(4, Disease); // Pass the comma-separated diseases
        pstmt.setInt(5, ages);
        pstmt.setInt(6, height);
        pstmt.setInt(7, weight);

        return pstmt.executeQuery();
    }
}