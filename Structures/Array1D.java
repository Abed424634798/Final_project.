public class Array1D{
  private int limit;
  private int[] quantity;
  
  public Array1D(int limit){
    this.quantity = new int[limit];
    this.limit=limit;
  }
  
  public int getLimit(){
    return this.limit;
  }
  
  public void setQuantity(int index,int value){
    if(index<0 || index>=quantity.length) return;
    this.quantity[index]=value;
    
  }
  
  public int getQuantity(int index){
    if(index<0 || index>=quantity.length) return null;
    return this.quantity[index];
  }
  
  public void addQuantity(int index, int value){
    if(index<0 || index>=quantity.length) return;
    quantity[index]+=value;
    
  }
  
  public int getTotal(){
    int total=0;
    for(int i=0;i<quantity.length;i++){
      total+=quantity[i];
    }
    return total;
  }
  
  public String display(String[] names){
    StringBuilder sb = new StringBuilder();
    for(int i=0; i<quantity.length; i++){
      sb.append(names[i]+": "+quantity[i]+"\n");
    }
    return sb.toString();
  }
}
