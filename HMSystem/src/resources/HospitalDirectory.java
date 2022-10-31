/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resources;

/**
 *
 * @author diksharawat
 */
public class HospitalDirectory {
    
    Hospital hospital;
    
    City city;
    
    Community community;

    public HospitalDirectory(Hospital hospital, City city, Community community) {
        this.hospital = hospital;
        this.city = city;
        this.community = community;
    }

    public Hospital getHospital() {
        return hospital;
    }

    public void setHospital(Hospital hospital) {
        this.hospital = hospital;
    }

    public City getCity() {
        return city;
    }

    public void setCity(City city) {
        this.city = city;
    }

    public Community getCommunity() {
        return community;
    }

    public void setCommunity(Community community) {
        this.community = community;
    }

    @Override
    public String toString() {
        return "Directory" + hospital.toString();
    }
    
    
    
}
