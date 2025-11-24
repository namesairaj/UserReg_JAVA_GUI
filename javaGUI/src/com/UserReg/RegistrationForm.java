package com.UserReg;

import javax.swing.*;
import javax.swing.event.ChangeEvent;
import javax.swing.event.ChangeListener;

import java.awt.*;
import java.awt.event.*;

public class RegistrationForm extends JFrame {

    private JTextField tfFirst, tfMiddle, tfLast, tfEmail;
    private JSlider ageSlider;
    private JComboBox<String> cbSex, cbCity;
    private JTextArea taAddress;
    private JLabel statusLabel;
    private JLabel ageValueLabel;


    public RegistrationForm() {

        super("User Registration Form");
        setSize(450, 520);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        setLayout(new GridBagLayout());
        GridBagConstraints c = new GridBagConstraints();

        c.insets = new Insets(5, 5, 5, 5);
        c.fill = GridBagConstraints.HORIZONTAL;

        // FIRST NAME
        c.gridx = 0; c.gridy = 0;
        add(new JLabel("First Name *:"), c);

        c.gridx = 1;
        tfFirst = new JTextField();
        add(tfFirst, c);

        // MIDDLE NAME
        c.gridx = 0; c.gridy = 1;
        add(new JLabel("Middle Name *:"), c);

        c.gridx = 1;
        tfMiddle = new JTextField();
        add(tfMiddle, c);

        //  LAST NAME 
        c.gridx = 0; c.gridy = 2;
        add(new JLabel("Last Name *:"), c);

        c.gridx = 1;
        tfLast = new JTextField();
        add(tfLast, c);

        // EMAIL  
        c.gridx = 0; c.gridy = 3;
        add(new JLabel("Email *:"), c);

        c.gridx = 1;
        tfEmail = new JTextField();
        add(tfEmail, c);

        // AGE SLIDER 
        c.gridx = 0; c.gridy = 4;
        add(new JLabel("Age:"), c);

        c.gridx = 1;
        ageSlider = new JSlider(0, 60, 18);
        ageSlider.setMajorTickSpacing(10);
        ageSlider.setPaintTicks(true);
        ageSlider.setPaintLabels(true);
        add(ageSlider, c);
        
        c.gridx = 1; c.gridy = 5;
        ageValueLabel = new JLabel("Age: 18");
        add(ageValueLabel, c);
        
        ageSlider.addChangeListener(new ChangeListener() {
            public void stateChanged(ChangeEvent e) {
                ageValueLabel.setText("Age: " + ageSlider.getValue());
            }
        });

        // SEX 
        c.gridx = 0; c.gridy = 6;
        add(new JLabel("Sex:"), c);

        c.gridx = 1;
        cbSex = new JComboBox<>(new String[]{"Male", "Female", "Other"});
        add(cbSex, c);

        // CITY 
        c.gridx = 0; c.gridy = 7;
        add(new JLabel("City:"), c);

        c.gridx = 1;
        cbCity = new JComboBox<>(new String[]{"Chhatrapati Sambhajinagar", "Pune", "Mumbai", "Jalna","Nashik"});
        add(cbCity, c);

        // ADDRESS
        c.gridx = 0; c.gridy = 8;
        add(new JLabel("Address *:"), c);

        c.gridx = 1;
        taAddress = new JTextArea(4, 20);
        add(new JScrollPane(taAddress), c);

        // BUTTONS 
        JButton btnSave = new JButton("Save Data");
        JButton btnClear = new JButton("Clear Form");

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(btnSave);
        buttonPanel.add(btnClear);

        c.gridx = 0; c.gridy = 9; c.gridwidth = 2;
        add(buttonPanel, c);

        //  STATUS
        statusLabel = new JLabel("Ongoing register.");
        c.gridy = 10;
        add(statusLabel, c);

        // SAVE BUTTON 
        btnSave.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                saveData();
            }
        });

        // CLEAR BUTTON 
        btnClear.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent e) {
                clearForm();
            }
        });
    }

    // SAVE METHOD 
    private void saveData() {

        String f = tfFirst.getText();
        String m = tfMiddle.getText();
        String l = tfLast.getText();
        String email = tfEmail.getText();
        int age = ageSlider.getValue();
        String sex = cbSex.getSelectedItem().toString();
        String city = cbCity.getSelectedItem().toString();
        String address = taAddress.getText();

        String result = Validator.validate(f, m, l, email, address);

        if (!result.equals("OK")) {
            statusLabel.setText(result);
            return;
        }

        boolean success = DBConnection.insertUser(f, m, l, email, age, sex, city, address);

        if (success) {
            statusLabel.setText("User saved successfully!");
        } else {
            statusLabel.setText("Error saving user to database.");
        }
    }

    // CLEAR METHOD 
    private void clearForm() {
        tfFirst.setText("");
        tfMiddle.setText("");
        tfLast.setText("");
        tfEmail.setText("");
        ageSlider.setValue(18);
        cbSex.setSelectedIndex(0);
        cbCity.setSelectedIndex(0);
        taAddress.setText("");
        statusLabel.setText("Form cleared.");
    }
}
