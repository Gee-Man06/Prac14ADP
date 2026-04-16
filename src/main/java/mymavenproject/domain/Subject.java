/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mymavenproject.domain;

/**
 *
 * @author manga
 */
public class Subject  {
    private   String subCode;
    private String subjectDescription;
    
    public Subject(){  
    }
    public Subject(String subCode,String subjectDescription){
        this.subCode = subCode;
        this.subjectDescription = subjectDescription;
    }

    public String getSubCode() {
        return subCode;
    }

    public String getSubjectDescription() {
        return subjectDescription;
    }

    public void setSubCode(String subjectCode) {
        this.subCode = subjectCode;
    }

    public void setSubjectDescription(String subjectDescription) {
        this.subjectDescription = subjectDescription;
    }

    @Override
    public String toString() {
        return "Subject{" + "subCode=" + subCode + ", subjectDescription=" + subjectDescription + '}';
    }
    
    
}
