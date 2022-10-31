/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resources;

/**
 *
 * @author shikhasingh
 */
public class Hospital {
    String name;
    String bedCount;
    
    public Hospital(String name, String bedCount) {
        this.name = name;
        this.bedCount = bedCount;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getBedCount() {
        return bedCount;
    }

    public void setBedCount(String bedCount) {
        this.bedCount = bedCount;
    }

    @Override
    public String toString() {
        return name;
    }
    
    
    
}
