package com.mycompany.project1;

public abstract class Person implements IPerson
{
	private final int id;
    private String name;
    private String phoneNumber;
    private LinkedList<IRide> rideHistory;
    
    
    public Person(int id, String name, String phoneNumber) {
        this.id = id;
        this.name = name;
        setPhoneNumber(phoneNumber);   // validates
        this.rideHistory = new LinkedList<IRide>();
    }
    public int getId() { return id; }

    public String getName() { return name; }

    public void setName(String name) { this.name = name; }

    public String getPhoneNumber() { return phoneNumber; }


// must be exactly 10 digits, otherwise throw
    public void setPhoneNumber(String phoneNumber) {
        if (phoneNumber == null || phoneNumber.length() != 10)
            throw new IllegalArgumentException("Phone must be exactly 10 digits");
        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (c < '0' || c > '9')
                throw new IllegalArgumentException("Phone must be digits only");
        }
        this.phoneNumber = phoneNumber;
    }
    public LinkedList<IRide> getRideHistory() { return rideHistory; }
    
       public String toString() {
        return "ID: " + id + ", Name: " + name + ", Phone: " + phoneNumber;
    }
}
