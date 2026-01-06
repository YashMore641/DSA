class Node{
    int data;
    Node next;
    public Node(int x){
        this.data = x;
        next = null;
    }
}
class LinkedList{
    Node head = null;


    public void add(int data){
        Node newNode = new Node(data);
        if(head == null)
            head = newNode;
        else{
            Node current = head;
            while(current.next!=null){
                current = current.next;
            }
            current.next = newNode;
        }
    }

    public void printList(){
        Node curr = head;
        while(curr!=null){
            System.out.print(curr.data+" ");
            curr = curr.next;
        }

    }
}
public class Main1 {
    public static void main(String[] args) {
        LinkedList l = new LinkedList();
        l.add(6);
        l.add(7);
        l.add(90);
        l.printList();
    }
}
