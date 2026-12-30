package model;

public class Volunteer {

    private String volunteerId;
    private String name;
    private String assignedCenter;

    public Volunteer(String volunteerId, String name, String assignedCenter){
        this.volunteerId = volunteerId;
        this.name = name;
        this.assignedCenter = assignedCenter;
    }

    public String getVolunteerId(){ return volunteerId; }
    public String getName(){ return name; }
    public String getAssignedCenter(){ return assignedCenter; }

    public void setName(String name){ this.name = name; }
    public void setAssignedCenter(String center){ this.assignedCenter = center; }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof Volunteer)) return false;
        Volunteer other = (Volunteer) obj;
        return this.volunteerId.equals(other.volunteerId);
    }

    @Override
    public int hashCode(){
        return volunteerId.hashCode();
    }

     @Override
    public String toString(){
        return volunteerId + " | " + name + " | Center: " + assignedCenter;
    }
}
