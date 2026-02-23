/*
 * Class: CMSC203 CRn 32324
 * Instructor: Grigory Grinberg
 * Description: This class holds all the data for a single patient, including their name, address, and emergency contact.
 * Due: 01/23/2026
 * Platform/compiler: Eclipse IDE
 * I pledge that I have completed the programming assignment independently.
 * I have not copied the code from a student or any source.
 * Student: Moulaye Sidi
 */

public class Procedure {
// Procedure details
private String procedureName;
private String procedureDate;
private String practitionerName;
private double procedureCost; 
// 1. Default constructor (no arguments)
public Procedure() {
 procedureName = "";
 procedureDate = "";
 practitionerName = "";
 procedureCost = 0.0;
    }
// 2. Constructor for name and date only
    public Procedure(String pName, String pDate) {
  procedureName = pName;
   procedureDate = pDate;
      // Setting default values for the remaining attributes
     practitionerName = "";
      procedureCost = 0.0;
    }
  // 3. Constructor for all attributes
    public Procedure(String pName, String pDate, String docName, double cost) {
     procedureName = pName;
    procedureDate = pDate;
     practitionerName = docName;
    procedureCost = cost;
    }
    // --- Accessors and Mutators (Getters / Setters) ---
    
    public String getProcedureName() { return procedureName; }
    public void setProcedureName(String pName) { procedureName = pName; }
    public String getProcedureDate() { return procedureDate; }
    public void setProcedureDate(String pDate) { procedureDate = pDate; }
   public String getPractitionerName() { return practitionerName; }
  public void setPractitionerName(String docName) { practitionerName = docName; }
 public double getCharges() { return procedureCost; }
    public void setCharges(double cost) { procedureCost = cost; }
    // --- Method to display procedure details formatted nicely ---
  public String toString() {
   return "\tProcedure: " + procedureName + "\n" +
          "\tProcedureDate=" + procedureDate + "\n" +
           "\tPractitioner=" + practitionerName + "\n" +
            "\tCharge=" + procedureCost;
    }
}