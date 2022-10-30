/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package persistence;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import resources.Hospital;
import resources.Person;

/**
 *
 * @author diksharawat
 */
public class HMData {
    
    //System Admin Login Details
    Map<String, String> adminCreds = new HashMap<String,String>(1);
    
    //Person List
    List<Person> personList;
    
    List<Hospital> hospitalList;
    
    public HMData(){
        adminCreds.put("Admin","Admin123");
        personList = new ArrayList<Person>();
    }
    
    public Map<String, String> getAdminCreds() {
        return adminCreds;
    }
    
    public void addPerson(Person p) {
        personList.add(p);
    }
    
    public void addHospital(Hospital h) {
        hospitalList.add(h);
    }
    
    public List<Hospital> getHospitalList() {
        return hospitalList;
    }
    
    
    
    
    
    //Encounter Directory

    


    
    
    
}
