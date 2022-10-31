/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resources;

import model.*;

/**
 *
 * @author shikhasingh
 */
class Doctor {
    
    String name;
    
    String Specialization;
    
    String City;

    public Doctor(String name, String specialization, String city) {
        this.name = name;
        this.Specialization = specialization;
        this.City = city;
    
}

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialization() {
        return Specialization;
    }

    public void setSpecialization(String Specialization) {
        this.Specialization = Specialization;
    }

    public String getCity() {
        return City;
    }

    public void setCity(String City) {
        this.City = City;
    }
    
@Override
    public String toString() {
        return name;
    }
}