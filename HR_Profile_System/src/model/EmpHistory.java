  /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.util.ArrayList;

/**
 *
 * @author shikhasingh
 */
public class EmpHistory {
    
    private ArrayList<Employee> emphistory;
   
    public EmpHistory(){
        this.emphistory = new ArrayList<Employee>();
    }

    public ArrayList<Employee> getHistory() {
        return emphistory;
    }

    public void setHistory(ArrayList<Employee> history) {
        this.emphistory = history;
    }
   
    public Employee addNewProfileData(){
       
        Employee newProfileData = new Employee();
        emphistory.add(newProfileData);
        return newProfileData;
       
    }
   
    public void deleteProfiles(Employee e){
        emphistory.remove(e);
       
    }
    
    public void updateentry (int index,Employee e){
        emphistory.set(index,e);
    }
   
}
    

