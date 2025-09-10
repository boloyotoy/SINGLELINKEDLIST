public class Linkedlist {
    Node head;
    Node tail;
    

    public void addToTail(int data){
        if(head == null){
            //list is empty
            head = tail = new Node(data,null);
        }else{
            tail.next = new Node(data, null);
            tail = tail.next;
        }
    }

    public void addToHead(int data){
        if(head == null){
            //list is empty
            head = tail = new Node(data, null);

        }else{
            head = new Node(data,head);
        }
    }


    public void removeHead(){
        Node tmp  = head;
        head = head.next;
        tmp.next = null;
        tmp = null;
        
    }

    public void showdata(){
        for(Node tmp = head; tmp != null; tmp = tmp.next){
            System.out.printf("[%d]", tmp.data);
        }
    }



}
