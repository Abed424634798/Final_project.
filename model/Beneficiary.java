package model;

public class Beneficiary implements Comparable<Beneficiary> {

    private int id;
    private String name;
    private String area;
    private String phone;
    private int familySize;

    public Beneficiary(int id, String name, String area, String phone, int familySize){
        this.id = id;
        this.name = name;
        this.area = area;
        this.phone = phone;
        this.familySize = familySize;
    }

    public int getId(){ return id; }
    public String getName(){ return name; }
    public String getArea(){ return area; }
    public String getPhone(){ return phone; }
    public int getFamilySize(){ return familySize; }

    public void setName(String name){ this.name = name; }
    public void setArea(String area){ this.area = area; }
    public void setPhone(String phone){ this.phone = phone; }
    public void setFamilySize(int familySize){ this.familySize = familySize; }

    @Override
    public int compareTo(Beneficiary other){
        return Integer.compare(this.id, other.id);
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof Beneficiary)) return false;
        Beneficiary other = (Beneficiary) obj;
        return this.id == other.id;
    }

    @Override
    public int hashCode(){
        return Integer.hashCode(id);
    }

     @Override
    public String toString(){
        return id + " | " + name + " | " + area + " | " + phone + " | Family: " + familySize;
    }
}
