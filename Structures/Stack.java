public class Stack<T>{
  Node<T> head;
  public Stack(){
    head=null;
  }
  public void push(T data){
    Node<T> newNode = new Node<>(data);
    newNode.next=head;
    head=newNode;
  }
  public T pop(){
    if (!isEmpty())
    {
    Node<T> delet=head;
    head = head.next;
    return delet.data;
    } else {
      return null;
    }
  }
  
  public void peek(){
    System.out.println(head.data);
  }
  
  public boolean isEmpty(){
    return head == null;
  }
  
  
}
