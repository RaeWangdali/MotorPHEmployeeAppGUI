/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui.model;

public class Employee {
    private String employeeID, lastName, firstName, birthDate, address, phoneNumber, sss, philhealth, tin, pagibig;
    private double hoursWorked;

    public Employee(String employeeID, String lastName, String firstName, String birthDate,
                    String address, String phoneNumber, String sss, String philhealth,
                    String tin, String pagibig, double hoursWorked) {
        this.employeeID = employeeID;
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.address = address;
        this.phoneNumber = phoneNumber;
        this.sss = sss;
        this.philhealth = philhealth;
        this.tin = tin;
        this.pagibig = pagibig;
        this.hoursWorked = hoursWorked;
    }

    public String getEmployeeID() { return employeeID; }
    public String getLastName() { return lastName; }
    public String getFirstName() { return firstName; }
    public String getPhoneNumber() { return phoneNumber; }
    public double getHoursWorked() { return hoursWorked; }
}

