/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package model;
import java.util.ArrayList;
/**
 *
 * @author shah0
 */

public class PatientDirectory {
    private ArrayList<Patient> patient_list;
    
    public PatientDirectory(){
    patient_list = new ArrayList<>();
    }

    public ArrayList<Patient> getPatientList() {
        return patient_list;
    }

    public void setPatientList(ArrayList<Patient> patientList) {
        this.patient_list = patientList;
    }
    
    public void addNewPatient(Patient patient){
    patient_list.add(patient);
    }
    
}
