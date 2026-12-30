public class SimpleQueue<T>{
  Node<T> head;
  Node<T> rear;
  int size;
  public SimpleQueue(){
   head = null; 
   rear = null;
   size = 0;
  }
  public boolean isEmpty(){
    return size == 0;
  }
  public void enqueue(T data){
    Node<T> newNode = new Node<>(data);
    if (isEmpty()){
      head = newNode;
      rear = newNode;
  } else {
    rear.next = newNode;
    rear = newNode;
  }
  size++;
 }
  public void dequeue(){
    if (isEmpty()){
      return;
    } else {
      head = head.next;
      size--;
    }
  }
  public Node<T> peek(){
  //display first object in queue
  return head;
  }
  public void display(){
    if(isEmpty()){
      return;
    } else if(head == rear){
      //display head...
    } else {
      Node<T> current = head;
      while(current.next!= null){
        //display all queue...
      }
    }
  }  
}
