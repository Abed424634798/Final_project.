public class PriorityQueue<T>{
  class Node<T>{
    T data;
    Node<T> next;
    int priority;
    public Node(T data,int p){
      this.data=data;
      this.next=null;
      this.priority=p;
    }
  }
  Node<T> head;
  int size;
  
  //.............
  
  public boolean isEmpty(){
    return head==null;
  }
  
  public void inqueue(T data,int p){
    Node<T> newNode = new Node<>(data,p);
    if (isEmpty()){
      head=newNode;
      
    }else if (newNode.priority < head.priority){
      newNode.next = head;
      head=newNode;
    } else {
      for(Node<T> i = head; i != null; i=i.next){
        if(i.next==null){
          i.next=newNode;
          break;
        } else if(i.next.priority > newNode.priority){
          newNode.next=i.next;
          i.next=newNode;
          break;
        } 
      }
    }
    size++;
  }
  
  public Node<T> dequeue(){
    if (isEmpty()){
      return null;
    } else {
    Node<T> deleted = head;
    head = head.next;
    size--;
    return deleted;
    }
  }
  
  public Node<T> peek(){
    return head;
  }
  public void display(){
    for(Node<T>i=head; i!=null; i=i.next){
      System.out.println(i.data);
    }
  }
  
}
