public class Bag<T> {

    private T[] items;
    private int size;
    private int capacity;

    @SuppressWarnings("unchecked")
    public Bag(int capacity){
        if (capacity <= 0) throw new IllegalArgumentException("Capacity must be > 0");
        this.capacity = capacity;
        this.items = (T[]) new Object[capacity];
        this.size = 0;
    }

    public boolean isEmpty(){
        return size == 0;
    }

    public boolean isFull(){
        return size == capacity;
    }

    public int size(){
        return size;
    }

    public int getCapacity(){
        return capacity;
    }

    public boolean add(T data){
        if (isFull()){
            return false;           
        items[size] = data;
        size++;
        return true;
    }}

    public boolean contains(T data){
        for (int i = 0; i < size; i++){
            if (items[i].equals(data)){
                return true;
            }
        }
        return false;
    }

    public T remove(T data){
        for (int i = 0; i < size; i++){
            if (items[i].equals(data)){
                T removed = items[i];
                for (int j = i; j < size - 1; j++){
                    items[j] = items[j + 1];
                }
                items[size - 1] = null;  
                 size--;
                return removed;
            }
        }
        return null;   
            }

    public String display(){
        if (isEmpty()){
            return "Bag is empty.";
        }
        StringBuilder sb = new StringBuilder("Bag [ ");
        for (int i = 0; i < size; i++){
            sb.append(items[i]).append(" ");
        }
        sb.append("]  size=").append(size).append("/").append(capacity);
        return sb.toString();
    }
}
