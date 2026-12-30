package model;

public class ReliefCenter {

    private String centerId;
    private String name;
    private String location;
    private int capacity;
    private int currentLoad;   
    
    public ReliefCenter(String centerId, String name, String location, int capacity){
        this.centerId = centerId;
        this.name = name;
        this.location = location;
        this.capacity = capacity;
        this.currentLoad = 0;
    }

    public String getCenterId(){ return centerId; }
    public String getName(){ return name; }
    public String getLocation(){ return location; }
    public int getCapacity(){ return capacity; }
    public int getCurrentLoad(){ return currentLoad; }

    public void setName(String name){ this.name = name; }
    public void setLocation(String location){ this.location = location; }
    public void setCapacity(int capacity){ this.capacity = capacity; }

    public int getRemainingCapacity(){
        return capacity - currentLoad;
    }

    public boolean isFull(){
        return currentLoad >= capacity;
    }

    public boolean addLoad(int n){
        if (currentLoad + n > capacity) return false;
        currentLoad += n;
        return true;
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof ReliefCenter)) return false;
        ReliefCenter other = (ReliefCenter) obj;
        return this.centerId.equals(other.centerId);
    }

    @Override
    public int hashCode(){
        return centerId.hashCode();
    }

    @Override
    public String toString(){
        return centerId + " | " + name + " | " + location
             + " | Capacity: " + currentLoad + "/" + capacity;
    }
}
