class Node {
    int val;
    Node next;
    Node prev;
  Node(int val) {
        this.val = val;
        this.next = null;
        this.prev = null;
    }
}


public class ques1 {
    static Node createDLL(){
        Node head = null;
        Node prev = null;
        for (int i = 1; i <= 5; i++) {
            Node newNode = new Node(i * 10);
            
            newNode.next = null;
            newNode.prev = null;
            if (head == null) 
                head = newNode;
                if (prev != null) 
                    prev.next = newNode;
                    newNode.prev = prev;
                    prev = newNode;
                }
            
        
        return head;
    }
    public static void main(String[] args) {
    Node head = createDLL();
    Node temp = head;
    Node tail = null;
    while (temp != null) {
        System.out.print(temp.val + " ");
        tail = temp;
        temp = temp.next;
    }
    System.out.println();
    temp = tail;

}
}