package model;

public class StudentResult {

    private String usn;
    private String name;
    private double sgpa;
    private double cgpa;

    public String getUsn() {
    	return usn; 
    }
    
    public void setUsn(String usn) {
    	this.usn = usn; 
    }

    public String getName() { 
    	return name; 
    }
    
    public void setName(String name) {
    	this.name = name; 
    }

    public double getSgpa() {
    	return sgpa; 
    }
    
    public void setSgpa(double sgpa) {
    	this.sgpa = sgpa; 
    }

    public double getCgpa() {
    	return cgpa; 
    }
    
    public void setCgpa(double cgpa) {
    	this.cgpa = cgpa; 
    }
}