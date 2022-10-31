/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package resources;
import java.util.ArrayList;
/**
 *
 * @author shah0
 */


  public class EncounterHistory {
    
    private ArrayList<Encounter> encounter_history_list;

    public EncounterHistory() {
        encounter_history_list = new ArrayList<>();
    }

    
    public ArrayList<Encounter> getEncounterHistoryList() {
        return encounter_history_list;
    }

    public void setEncounterHistoryList(ArrayList<Encounter> encounterHistoryList) {
        this.encounter_history_list = encounterHistoryList;
    }
    
    public void addEncounterInList(Encounter encounter){
        encounter_history_list.add(encounter);
    }
    
    
}
