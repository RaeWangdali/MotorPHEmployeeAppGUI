/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui.gui;

import com.motorph.motorphemployeeappgui.model.Employee;
import com.motorph.motorphemployeeappgui.util.EmployeeManager;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.List;

public class EmployeeViewerGUI extends JFrame {
    public EmployeeViewerGUI() {
        setTitle("MotorPH - Employee Records");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 400);
        setLocationRelativeTo(null);

        List<Employee> employees = EmployeeManager.loadEmployees();
        String[] columnNames = {"Employee ID", "Last Name", "First Name", "Phone", "Hours Worked"};
        DefaultTableModel model = new DefaultTableModel(columnNames, 0);

        for (Employee emp : employees) {
            model.addRow(new Object[]{
                emp.getEmployeeID(),
                emp.getLastName(),
                emp.getFirstName(),
                emp.getPhoneNumber(),
                emp.getHoursWorked()
            });
        }

        JTable table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);
        setVisible(true);
    }
}
