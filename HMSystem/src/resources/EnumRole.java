/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package resources;

/**
 *
 * @author shikhasingh
 */
public enum EnumRole {
    SYSTEM_ADMIN,
    //COMMUNITY_ADMIN,
    //HOSPITAL_ADMIN,
    DOCTOR,
    PATIENT;
    
    public EnumRole getEnum(String role){
        EnumRole returnRole;
        if(role == "SYSTEM_ADMIN") {
            returnRole = EnumRole.SYSTEM_ADMIN;
       /* } else if (role == "COMMUNITY_ADMIN") {
            returnRole = EnumRole.COMMUNITY_ADMIN;
        } else if (role == "HOSPITAL_ADMIN") {
            returnRole = EnumRole.HOSPITAL_ADMIN;
        } else if (role == "DOCTOR") {*/
            returnRole = EnumRole.DOCTOR;
        } else {
            returnRole = EnumRole.PATIENT;
        }
        return returnRole;
    }
}
