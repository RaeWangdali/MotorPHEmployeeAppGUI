/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.motorph.motorphemployeeappgui.util;

import java.io.InputStreamReader;
import java.io.InputStream;
import com.opencsv.CSVReader;

public class AuthManager {
    public static boolean authenticate(String lastName, String firstName) {
        try (InputStream is = AuthManager.class.getClassLoader().getResourceAsStream("login_credentials.csv");
             CSVReader reader = new CSVReader(new InputStreamReader(is))) {
            String[] line;
            reader.readNext(); // skip header
            while ((line = reader.readNext()) != null) {
                if (line[0].equalsIgnoreCase(lastName) && line[1].equalsIgnoreCase(firstName)) {
                    return true;
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return false;
    }
}

