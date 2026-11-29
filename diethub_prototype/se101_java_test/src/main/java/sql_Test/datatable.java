package sql_Test;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.sql.*;

public class datatable extends javax.swing.JFrame {

    private DefaultTableModel tableModel; // Make it a class-level variable
    private JCheckBox weightGainCheckBox;
    private JCheckBox hypertensionCheckBox;
    private JCheckBox heartDiseaseCheckBox;
    private JCheckBox kidneyDiseaseCheckBox;

    public datatable() throws SQLException, ClassNotFoundException, InstantiationException, IllegalAccessException {
        setTitle("Meal Suggestions");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1000, 500);
        setLocationRelativeTo(null);
        setLayout(new BoxLayout(getContentPane(), BoxLayout.Y_AXIS));

        // Input Panel
        JPanel inputPanel = new JPanel();
        
        JTextField genderField = new JTextField(10);
        JTextField activityField = new JTextField(15);
        JTextField dietField = new JTextField(10);
        JTextField ageField = new JTextField(5);
        JTextField heightField = new JTextField(5);
        JTextField weightField = new JTextField(5);
        JButton submitBtn = new JButton("Get Suggestions");

        // Checkboxes for diseases
        weightGainCheckBox = new JCheckBox("Weight Gain");
        hypertensionCheckBox = new JCheckBox("Hypertension");
        heartDiseaseCheckBox = new JCheckBox("Heart Disease");
        kidneyDiseaseCheckBox = new JCheckBox("Kidney Disease");

        inputPanel.add(new JLabel("Gender:"));
        inputPanel.add(genderField);
        inputPanel.add(new JLabel("Activity:"));
        inputPanel.add(activityField);
        inputPanel.add(new JLabel("Diet:"));
        inputPanel.add(dietField);
        inputPanel.add(new JLabel("Select Diseases:"));
        inputPanel.add(weightGainCheckBox);
        inputPanel.add(hypertensionCheckBox);
        inputPanel.add(heartDiseaseCheckBox);
        inputPanel.add(kidneyDiseaseCheckBox);
        inputPanel.add(new JLabel("Age:"));
        inputPanel.add(ageField);
        inputPanel.add(new JLabel("Height:"));
        inputPanel.add(heightField);
        inputPanel.add(new JLabel("Weight:"));
        inputPanel.add(weightField);
        inputPanel.add(submitBtn);
        
        add(inputPanel);

        // Table Model
        tableModel = new DefaultTableModel(
            new String[]{"Breakfast", "Lunch", "Dinner", "Snack", "Daily Calorie Target", "Protein", "Sugar", "Sodium", "Calories", "Carbohydrates", "Fiber", "Fat"}, 0
        );
        JTable table = new JTable(tableModel);
        table.setDefaultEditor(Object.class, null);
        JScrollPane scrollPane = new JScrollPane(table);
        add(scrollPane);

        // Button Action
        submitBtn.addActionListener(e -> {
            try {
                String gender = genderField.getText();
                String activity = activityField.getText();
                String diet = dietField.getText();
                String goal = getSelectedDiseases(); // Get selected diseases
                int age = Integer.parseInt(ageField.getText());
                int height = Integer.parseInt(heightField.getText());
                int weight = Integer.parseInt(weightField.getText());

                // Clear existing data
                tableModel.setRowCount(0);

                sql data1 = new sql();
                data1.dbconn();
                ResultSet rs = data1.get_data(gender, activity, diet, goal, age, height, weight);

                while (rs.next()) {
                    tableModel.addRow(new Object[]{
                        rs.getString("BreakfastSuggestion"),
                        rs.getString("LunchSuggestion"),
                        rs.getString("DinnerSuggestion"),
                        rs.getString("SnackSuggestion"),
                        rs.getString("DailyCalorieTarget"),
                        rs.getString("Protein"),
                        rs.getString("Sugar"),
                        rs.getString("Sodium"),
                        rs.getString("Calories"),
                        rs.getString("Carbohydrates"),
                        rs.getString("Fiber"),
                        rs.getString("Fat")
                    });
                }
            } catch (Exception ex) {
                ex.printStackTrace();
                JOptionPane.showMessageDialog(this, "Invalid input or database error", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private String getSelectedDiseases() {
        StringBuilder diseases = new StringBuilder();
        if (weightGainCheckBox.isSelected()) diseases.append("Weight Gain,");
        if (hypertensionCheckBox.isSelected()) diseases.append("Hypertension,");
        if (heartDiseaseCheckBox.isSelected()) diseases.append("Heart Disease,");
        if (kidneyDiseaseCheckBox.isSelected()) diseases.append("Kidney Disease,");

        // Remove the last comma if there are any selected diseases
        if (diseases.length() > 0) {
            diseases.setLength(diseases.length() - 1); // Remove last comma
        }
        return diseases.toString();
    }

    public static void main(String args[]) {
        SwingUtilities.invokeLater(() -> {
            try {
                datatable frame = new datatable();
                frame.setVisible(true);
            } catch (Exception e) {
                e.printStackTrace();
            }
        });
    }
}