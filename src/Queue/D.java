package Queue;
import java.util.*;
class P_Node{
    int data;
    P_Node next;
    P_Node(int data){
        this.data=data;
        this.next=null;
    }
}
class P_Stack{
    P_Node top;
    void push(int data){
        P_Node newNode=new P_Node(data);
        newNode.next=top;
        top=newNode;
    }
    int findMiddle(){
        if(top==null){
            return -1;
        }
        P_Node slow=top;
        P_Node fast=top;
        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        return slow.data;
    }
    void display(){
        P_Node temp=top;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class D{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        P_Stack s=new P_Stack();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            s.push(sc.nextInt());
        }
        s.display();
        if(n==0)
            System.out.println("Stack is empty");
        else
            System.out.println("Middle element: "+s.findMiddle());
        sc.close();
    }
}