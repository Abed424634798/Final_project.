public class SingleLinkedList<T>{
  Node <T> head;
  Node <T> rear;
  int size;
  //_______
  
  public SingleLinkedList(){
    head = null;
    rear = null;
    size =0;
  }
  
  public boolean isEmpty(){
    return head == null;
  }
  
  public void addFirst(T data){
    if(isEmpty()){
      Node<T> newNode = new Node<>(data);
      head = newNode;
      rear = newNode;
    } else {
    Node<T> newNode = new Node<>(data);
    newNode.next = head;
    head = newNode;
    
    }
    size++;
  }
  
  public void addLast(T data){
    if(isEmpty()){
      Node<T> newNode = new Node<>(data);
      head = newNode;
      rear = newNode;
    } else {
      Node<T> newNode = new Node<>(data);
      rear.next=newNode;
      rear = newNode;
    }
     size++;
      }
      
  public T remove(T data){
    if(isEmpty()){
      return null;
    }
    if(head.data.equals(data)){
      Node<T> delet = head;
      head = head.next;
      if (head==null) rear = null;
      size--;
      return delet.data;
    } else {
        Node<T> deletNext = head;
        Node<T> delet;
    while(deletNext.next!=null){
      if(deletNext.next.data.equals(data)){
        if(deletNext.next == rear){
          rear = deletNext;
        }
        delet = deletNext.next;
        deletNext.next = deletNext.next.next;
        size--;
        return delet.data;
      } else {
        deletNext=deletNext.next;
      }
    }
    return null;
   }
   
  }
  
  public T removeFirst(){
    if(isEmpty()){
      return null;
    } else if(head == rear){
      Node<T> delet = head;
      head = null; rear = null;
      size--;
      return delet.data;
    }else{
      Node<T> deleted = head;
      head = head.next;
      size--;
      return deleted.data;
    }
  }
  
  public T search(T data){
    int k =0;
    for(Node<T> i=head; k<size; i=i.next){
      if(i.data.equals(data)){
        return i.data;
      }
      k++;
    }
    return null;
  }
  
  public void display(){
    int k =0;
    for(Node<T> i=head; k<size; i=i.next){
      System.out.println(i.data);
      k++;
    }
  }
  
}
