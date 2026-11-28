package Queue;
import java.util.*;
class PNode{
    int data;
    PNode next;
    PNode(int data){
        this.data=data;
        this.next=null;
    }
}
class Stack{
    PNode top;
    void push(int data){
        PNode newNode=new PNode(data);
        newNode.next=top;
        top=newNode;
    }
    int pop(){
        int data=top.data;
        top=top.next;
        return data;
    }
    boolean isEmpty(){
        return top==null;
    }
    void display(){
        PNode temp=top;
        while(temp!=null){
            System.out.print(temp.data+" ");
            temp=temp.next;
        }
        System.out.println();
    }
}
public class C{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Stack s1=new Stack();
        Stack s2=new Stack();
        int n=sc.nextInt();
        for(int i=0;i<n;i++){
            s1.push(sc.nextInt());
        }
        s1.display();
        while(!s1.isEmpty()){
            s2.push(s1.pop());
        }
        s2.display();
        sc.close();
    }
}