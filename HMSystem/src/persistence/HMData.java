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
//import resources.Doctor;
import resources.City;
import resources.Community;
import resources.EnumRole;
import resources.Hospital;
import resources.HospitalDirectory;
import resources.House;
import resources.Person;

/**
 *
 * @author shikhasingh
 */
public class HMData {
    
    //System Admin Login Details
    Map<String, String> adminCreds = new HashMap<String,String>(1);
    
    //Person List
    List<Person> personList;
    
    List<Hospital> hospitalList;
    
    List<City> cityList;
    
    List<House> houseList;
    
    List<Community> communityList;
    
    List<HospitalDirectory> hospitalDirectoryList;
    
  //  List<Doctor> doctorList;
    
    public HMData(){
        adminCreds.put("Admin","Admin123");
        this.personList = new ArrayList<Person>();
        this.cityList = new ArrayList<City>();
        this.houseList = new ArrayList<House>();
        this.communityList = new ArrayList<Community>();
        this.hospitalList = new ArrayList<Hospital>();
        this.hospitalDirectoryList = new ArrayList<HospitalDirectory>();
        // Added Sample Person
        this.personList.add(new Person("Diksha","Diksha123","Diksha","123",EnumRole.COMMUNITY_ADMIN));
        this.personList.add(new Person("Rishabh","Diksha123","Rishabh","123",EnumRole.DOCTOR));
        this.personList.add(new Person("Shikha","Diksha123","Shikha","123",EnumRole.PATIENT));
        // Added Sample Cities
        this.cityList.add(new City("Boston", "Massashuttes", "US"));
        this.cityList.add(new City("Allston", "Massashuttes", "US"));
        // Added Sample House
        this.houseList.add(new House("Apt 2","11 Scottfield Rd","02134"));
        this.houseList.add(new House("Apt 3","11 Scottfield Rd","02134"));
        // Added Sample Community
        this.communityList.add(new Community("Hindu", "1800", "Live and Let Live"));
        this.communityList.add(new Community("Test", "2022", "GG"));
        // Added Sample Hospital
        this.hospitalList.add(new Hospital("Fortis","100"));
        this.hospitalList.add(new Hospital("WockHard","100"));
        //Added Sample DoctorDetails
     //   this.doctorList.add(new Doctor("Derik","Neuro","Boston"));
    }
    
    public Map<String, String> getAdminCreds() {
        return adminCreds;
    }
    
    public void addPerson(Person p) {
        personList.add(p);
    }
    
    public void updatePerson(int index, Person p) {
        this.personList.set(index, p);
    }
    
    public void deletePerson(Person person) {
        personList.remove(person);
    }
    
    public List<Person> getPersonList() {
        return personList;
    }
    
    // Hospital Methods
    public void addHospital(Hospital h) {
        hospitalList.add(h);
    }
    
    public List<Hospital> getHospitalList() {
        return hospitalList;
    }
    
    public void updateHospital(int index, Hospital h) {
        hospitalList.set(index, h);
    }
    
    public void deleteHospital(Hospital c) {
        hospitalList.remove(c);
    }
    
    //City Methods
    
    public void addCity(City c) {
        cityList.add(c);
    }
    
    public List<City> getCity() {
        return cityList;
    }
    
    public void updateCity(int index, City c) {
        cityList.set(index, c);
    }
    
    public void deleteCity(City c) {
        cityList.remove(c);
    }
    
    //House Methods
    
    public void addHouse(House c) {
        houseList.add(c);
    }
    
    public List<House> getHouse() {
        return houseList;
    }
    
    public void updateHouse(int index, House c) {
        houseList.set(index, c);
    }
    
    public void deleteHouse(House c) {
        houseList.remove(c);
    }
    
    //Community Methods
    
    public void addCommunity(Community c) {
        communityList.add(c);
    }
    
    public List<Community> getCommunity() {
        return communityList;
    }
    
    public void updateCommunity(int index, Community c) {
        communityList.set(index, c);
    }
    
    public void deleteCommunity(Community c) {
        communityList.remove(c);
    }
    //Hospital Directory Methods
    
    public void addHospitalDir(HospitalDirectory c) {
        hospitalDirectoryList.add(c);
    }
    
    public List<HospitalDirectory> getHospitalDir() {
        return hospitalDirectoryList;
    }
    
    public void updateHospitalDir(int index, HospitalDirectory c) {
        hospitalDirectoryList.set(index, c);
    }
    
    public void deleteHospitalDir(HospitalDirectory c) {
        hospitalDirectoryList.remove(c);
    }
    //Doctor method

  /*  public void addDoctor(Doctor d) {
        doctorList.add(d);
    }
    
    public List<Doctor> getDoctor() {
        return doctorList;
    }
    
    public void update(int index, Doctor d) {
        doctorList.set(index, d);
    }
    
    public void deleteDoctor(Doctor d) {
        doctorList.remove(d);
    }

    private static class Doctor {

        public Doctor() {
        }
    }*/
    }
    


