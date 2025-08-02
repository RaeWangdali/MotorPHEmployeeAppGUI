/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui.util;

import com.motorph.motorphemployeeappgui.model.Employee;
import com.opencsv.CSVReader;
import java.io.InputStreamReader;
import java.io.InputStream;
import java.util.*;

public class EmployeeManager {
    public static List<Employee> loadEmployees() {
        List<Employee> employees = new ArrayList<>();
        try (InputStream is = EmployeeManager.class.getClassLoader().getResourceAsStream("employees.csv");
             CSVReader reader = new CSVReader(new InputStreamReader(is))) {
            String[] line;
            reader.readNext(); // skip header
            while ((line = reader.readNext()) != null) {
                String empID = line[0];
                String lastName = line[1];
                String firstName = line[2];
                String birthDate = line[3];
                String address = line[4];
                String phone = line[5];
                String sss = line[6];
                String philhealth = line[7];
                String tin = line[8];
                String pagibig = line[9];
                double hoursWorked = Double.parseDouble(line[10]);

                employees.add(new Employee(empID, lastName, firstName, birthDate, address,
                        phone, sss, philhealth, tin, pagibig, hoursWorked));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return employees;
    }
}

