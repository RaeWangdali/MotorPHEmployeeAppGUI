/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui.gui;

import com.motorph.motorphemployeeappgui.util.AuthManager;
import javax.swing.*;

public class LoginScreen {
    public static void main(String[] args) {
        JTextField lastNameField = new JTextField();
        JTextField firstNameField = new JTextField();
        Object[] fields = {
            "Last Name:", lastNameField,
            "First Name:", firstNameField
        };

        int option = JOptionPane.showConfirmDialog(null, fields, "MotorPH Login", JOptionPane.OK_CANCEL_OPTION);

        if (option == JOptionPane.OK_OPTION) {
            String lastName = lastNameField.getText().trim();
            String firstName = firstNameField.getText().trim();

            if (AuthManager.authenticate(lastName, firstName)) {
                JOptionPane.showMessageDialog(null, "Login Successful!");
                new EmployeeViewerGUI(); // launches main GUI
            } else {
                JOptionPane.showMessageDialog(null, "Login Failed. Try Again.");
            }
        }
    }
}

