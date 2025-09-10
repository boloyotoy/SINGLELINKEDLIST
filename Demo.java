public class Demo {
    public static void main(String[]args){
        Linkedlist list = new Linkedlist();

        list.addToTail(10);
        list.addToTail(20);
        list.addToHead(5);

        list.showdata();

      


        list.addToHead(22);
        list.addToHead(30);
        list.addToHead(55);

        list.showdata();
    }
    
}
