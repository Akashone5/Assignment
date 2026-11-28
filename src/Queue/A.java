package Queue;
import java.util.*;
class Node{
    char data;
    Node next;
    Node(char data){
        this.data=data;
        this.next=null;
    }
}
class Q_Stack{
    Node top;
    void push(char data){
        Node newNode=new Node(data);
        newNode.next=top;
        top=newNode;
    }
    char pop(){
        char data=top.data;
        top=top.next;
        return data;
    }
    boolean isEmpty(){
        return top==null;
    }
}
public class A{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Stack s=new Stack();
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            s.push(str.charAt(i));
        }
        while(!s.isEmpty()){
            System.out.print(s.pop());
        }
        sc.close();
    }
}