import java.util.NoSuchElementException;

public class Circular_Singly_linked_list {
    private ListNode last;
    private int length;

    private class ListNode{
        private ListNode next;
        private int data;

        public ListNode (int data){
            this.data = data;
        }
    }
    public Circular_Singly_linked_list(){
        last = null;
        length = 0;
    }

    public int length(){
        return length;
    }

    public boolean isEmpty(){
        return length ==0;
    }

    public void printData(){
        if(last == null){
            return;
        }
        ListNode first = last.next;
        while(first != last){
            System.out.print(first.data + " ");
            first = first.next;
        }
        System.out.print(first.data+" ");
    }

    public void insertFirstNode(int data){
          ListNode temp = new ListNode(data);
          if(last==null){
              last = temp;
          }
          else{
              temp.next = last.next;
          }
          last.next = temp;
          length ++;
    }

    public void insertLastNode(int data){
        ListNode temp = new ListNode(data);
        if(last == null){
            last = temp;
            last.next = last;
        }
        else{
            temp.next = last.next;
            last.next = temp;
            last = temp;
        }
        length++;
    }

    public ListNode deleteFirstNode(){
        if(isEmpty()){
            throw new NoSuchElementException("Circular Linked List is already Empty");
        }
        ListNode temp = last.next;
        if(last.next == last){
            last = null;
        }
        else{
            last.next = temp.next;
        }
        temp.next = null;
        length--;
        return temp;
    }

    public void createCircularLinkedList(){
        ListNode first = new ListNode(1);
        ListNode secound  = new ListNode(5);
        ListNode third = new ListNode(10);
        ListNode fourth = new ListNode(15);

        first.next = secound;
        secound.next = third;
        third.next = fourth;
        fourth.next = first;

        last = fourth;
    }

    public static void main(String [] args){

        Circular_Singly_linked_list csll = new Circular_Singly_linked_list();
//        csll.insertFirstNode(3);
//        csll.insertFirstNode(5);
          csll.insertLastNode(1);
          csll.insertLastNode(8);
          csll.insertLastNode(10);
          csll.deleteFirstNode();
          csll.deleteFirstNode();
          csll.deleteFirstNode();
          csll.deleteFirstNode();
          csll.printData();

    }
}
