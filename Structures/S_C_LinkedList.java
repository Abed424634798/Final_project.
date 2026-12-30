public class S_C_LinkedList<T>{
  Node<T> head;
  Node<T> rear;
  Node<T> current;
  int size;
  
  public S_C_LinkedList(){
    head=null;
    rear = null;
    size=0;
  }
  
  public boolean isEmpty(){
    return size==0;
  }
  
  public void add(T data){
    if(isEmpty()){
      Node<T> newNode = new Node<>(data);
      head = newNode;
      rear = newNode;
      rear.next=head;
      current = head;
    } else {
      Node<T> newNode = new Node<>(data);
      rear.next= newNode;
      rear=newNode;
      rear.next=head;
    }
    size++;
  }
  
  public T search(T data){
    int l =0;
    for(Node<T> i=head; l<size; i=i.next){
      if(i.data.equals(data)){
        return i.data;
      }
      l++;
    }
    return null;
  }
  
  public T removeAt(T data){
    Node<T> delet;
   if(isEmpty()){
     return null;
    } else if(head==rear&&head.data.equals(data)){
      delet = head;
      head = null;
      rear = null;
      current = null;
      size--;
      return delet.data;
    }else if(head.data.equals(data)){
      delet = head;
      head = head.next;
      rear.next = head;
      if(current == delet){
        current = rear;
      }
      size--;
      return delet.data;
      }else if(rear.data.equals(data)){
        delet = rear;
        int l=0;
        for(Node<T> i=head; l<size; i=i.next ){
          if(i.next == rear){ rear=i; break;}
          l++;
        }
        rear.next=head;
        size--;
        if(current == delet){
        current = rear;
        }
        return delet.data;
      }else{
        int l=0;
        for(Node<T> i= head; l<size; i=i.next){
          if(i.next.data.equals(data)){
            delet = i.next;
            i.next = i.next.next;
            size--;
            if(current == delet){
            current = i;
            }
          return delet.data;
       }
       l++;
     }
   }
   return null;
  }
  
  public T next(){
    if(isEmpty()) return null;
     else if(current==null) current=head;
      else current = current.next;
       return current.data;
  }
  
  public T getCurrent(){
    if(isEmpty()) return null;
    else if(current==null) return null;
    return current.data;
  }
  
  public String display(){
    if(isEmpty()) return "Single Circular Linked List is empty.";
    else {
      StringBuilder sb = new StringBuilder("Circular Linked List [ ");
       int l=0;
      for (Node<T> i=head; l<size; i=i.next){
        if(l%3==0) sb.append("\n");
        sb.append(l+1+":").append(i.data).append(" ");
        l++;
      }
      return sb.toString();
    }
  }
  
  
}
