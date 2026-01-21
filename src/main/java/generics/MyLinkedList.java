package generics;

public class MyLinkedList<T> implements MyList<T> {
    private Node<T> head;
    private int size = 0;

    @Override
    public void add(T element) {

        if (head == null) {
            head = new Node<T>(element, null);
        }else{
            head = new Node<T>(element, head);
        }

        ++size;
    }

    @Override
    public T get(int index) {
        Node<T> node = head;

        for (int i = 0; i < index; ++i) {
            node = head.getPointer();
        }

        return node.getData();
    }

    @Override
    public void remove(Object o) {
        Node<T> currentNode = head;
        Node<T> prevNode = null;

        //remove node
        //if node i'm looking for is the head, i make the head's pointer the head
        //keep track of prev node, will point to my pointer

        while (currentNode != null){
            if (currentNode.getData().equals(o) && currentNode.equals(head)) {
                head = head.getPointer();
                --size;
                break;
            }

            if (currentNode.getData().equals(o) && prevNode != null) {
                prevNode.setPointer(currentNode.getPointer());
                --size;
                break;
            }
            prevNode = currentNode;
            currentNode = currentNode.getPointer();
        }
    }

    @Override
    public int at(Object o) {
        Node<T> currentNode = head;

        for (int i = 0; i < getSize(); ++i) {
            if (currentNode.getData().equals(o)){
                return i;
            }
            currentNode = currentNode.getPointer();
        }

        return -1;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public boolean isEmpty() {
        return head == null;
    }
}

class Node<T> {
    private T data;
    private Node<T> pointer;


    public Node(T data, Node<T> pointer) {
        this.data = data;
        this.pointer = pointer;
    }

    public T getData() {
        return data;
    }

    public void setData(T data) {
        this.data = data;
    }

    public Node<T> getPointer() {
        return pointer;
    }

    public void setPointer(Node<T> pointer) {
        this.pointer = pointer;
    }
}
