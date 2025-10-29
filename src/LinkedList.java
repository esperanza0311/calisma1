public class LinkedList {
    list head;
    public void append(int data){
        list newlist=new list(data);
        if (head==null){
            head=newlist;
            return;
        }
        list current=head;
        while (current.next!=null){
            current=current.next;
        }
        current.next=newlist;
    }
    public void printlist(){
        list current=head;
        while(current!=null){
            System.out.print(current.data+"->");
            current=current.next;

        }
        System.out.println("null");
    }

}
