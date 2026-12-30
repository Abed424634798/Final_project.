package model;

public class AidRequest implements Comparable<AidRequest> {

    private String requestId;
    private int beneficiaryId;
    private String aidType;
    private int priority;      
    private String status;     

    public static final int CRITICAL = 1;
    public static final int HIGH     = 2;
    public static final int MEDIUM   = 3;
    public static final int LOW      = 4;

    public AidRequest(String requestId, int beneficiaryId, String aidType, int priority){
        this.requestId = requestId;
        this.beneficiaryId = beneficiaryId;
        this.aidType = aidType;
        this.priority = priority;
        this.status = "Pending";
    }

    public String getRequestId(){ return requestId; }
    public int getBeneficiaryId(){ return beneficiaryId; }
    public String getAidType(){ return aidType; }
    public int getPriority(){ return priority; }
    public String getStatus(){ return status; }

    public void setAidType(String aidType){ this.aidType = aidType; }
    public void setPriority(int priority){ this.priority = priority; }
    public void setStatus(String status){ this.status = status; }

    public String getPriorityLabel(){
        switch (priority){
            case CRITICAL: return "Critical";
            case HIGH:     return "High";
            case MEDIUM:   return "Medium";
            case LOW:      return "Low";
            default:       return "Unknown";
        }
    }

    @Override
    public int compareTo(AidRequest other){
        return this.requestId.compareTo(other.requestId);
    }

    @Override
    public boolean equals(Object obj){
        if (this == obj) return true;
        if (!(obj instanceof AidRequest)) return false;
        AidRequest other = (AidRequest) obj;
        return this.requestId.equals(other.requestId);
    }

    @Override
    public int hashCode(){
        return requestId.hashCode();
    }

    @Override
    public String toString(){
        return requestId + " | Beneficiary: " + beneficiaryId
             + " | " + aidType + " | " + getPriorityLabel()
             + " | " + status;
    }
}
