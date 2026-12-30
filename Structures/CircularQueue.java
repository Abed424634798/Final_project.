public class CircularQueue<T>{
  int head;
  int rear;
  private T array[];
  int size;
  
  //________
  
  public boolean isFull(){
    return size == array.length;
  }
  
  public boolean isEmpty(){
    return size ==0;
  }
  public CircularQueue(int i){
    this.array=(T[])new Object[i];
    this.head=0;
    this.rear=0;
    this.size=0;
  }
  
  public void enqueue(T data){
  if(isFull()){
    return;
       } else {
        this.array[rear]=data;
        rear=(rear + 1)%array.length;
        size ++;
    }
    
  }
  
  public T dequeue(){
    if(!isEmpty()){
    T deleted = array[head];
    array[head] = null;
    head = (head + 1)% array.length;
    size --;
    return deleted;
  }else{return null;}
  }
  
  public void display(){
    int i;
    int k=0;
    for (i =head; k < size; i=(i+1)%array.length){
      System.out.println(array[i]);
      k ++;
    }
  }
}
