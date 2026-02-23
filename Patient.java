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

public class Patient {
// Declaring the attributes (grouped by category)
private String firstName, middleName, lastName;
private String streetAddress, city, state, zipCode;
private String phoneNumber;
 private String emergencyName, emergencyPhone;
// 1. Default constructor (no-arg)
 public Patient() {
 firstName = ""; 
 middleName = ""; 
 lastName = "";
 streetAddress = ""; 
 city = ""; 
 state = ""; 
 zipCode = "";
 phoneNumber = ""; 
 emergencyName = ""; 
 emergencyPhone = "";
    }
// 2. Constructor for names only
public Patient(String fName, String mName, String lName) {
firstName = fName;
middleName = mName;
lastName = lName;
// Initializing the rest to empty strings
streetAddress = ""; 
city = ""; 
state = ""; 
zipCode = "";
phoneNumber = ""; 
emergencyName = ""; 
emergencyPhone = "";
    }
// 3. Constructor for all attributes
 public Patient(String fName, String mName, String lName, String street, String cty, String st, String zip, String phone, String eName, String ePhone) {
 firstName = fName;
 middleName = mName;
 lastName = lName;
 streetAddress = street;
 city = cty;
state = st;
 zipCode = zip;
 emergencyName = eName;
 emergencyPhone = ePhone;
    }

    // --- Getters and Setters (Grouped by field) ---

    public String getFirstName() { return firstName; }
    public void setFirstName(String fName) { firstName = fName; }
public String getMiddleName() { return middleName; }
    public void setMiddleName(String mName) { middleName = mName; }
public String getLastName() { return lastName; }
public void setLastName(String lName) { lastName = lName; }
public String getStreetAddress() { return streetAddress; }
public void setStreetAddress(String street) { streetAddress = street; }
public String getCity() { return city; }
public void setCity(String cty) { city = cty; }
 public String getState() { return state; }
 public void setState(String st) { state = st; }
public String getZipCode() { return zipCode; }
 public void setZipCode(String zip) { zipCode = zip; }
public String getPhoneNumber() { return phoneNumber; }
public void setPhoneNumber(String phone) { phoneNumber = phone; }
public String getEmergencyName() { return emergencyName; }
 public void setEmergencyName(String eName) { emergencyName = eName; }
public String getEmergencyPhone() { return emergencyPhone; }
public void setEmergencyPhone(String ePhone) { emergencyPhone = ePhone; }
// --- Methods to build specific strings ---
 public String buildFullName() {
  return firstName + " " + middleName + " " + lastName;
    }
public String buildAddress() {
return streetAddress + " " + city + " " + state + " " + zipCode;
    }

 public String buildEmergencyContact() {
 return emergencyName + " " + emergencyPhone;
    }

    // --- Method to display patient details ---
    public String toString() {
   return "Patient info:\n" +
      "  Name: " + buildFullName() + "\n" +
      "  Address: " + buildAddress() + "\n" +
      "  EmergencyContact: " + buildEmergencyContact();
    }
}