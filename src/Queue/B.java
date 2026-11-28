package Queue;
import java.util.*;
class Palindrom{
    char data;
    Node next;
    Palindrom(char data){
        this.data=data;
        this.next=null;
    }
}
class PalStack{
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
public class B{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        Stack s=new Stack();
        String str=sc.nextLine();
        for(int i=0;i<str.length();i++){
            s.push(str.charAt(i));
        }
        boolean palindrome=true;
        for(int i=0;i<str.length();i++){
            if(str.charAt(i)!=s.pop()){
                palindrome=false;
                break;
            }
        }
        if(palindrome)
            System.out.println("Palin");
        else
            System.out.println("Not Palin");
        sc.close();
    }
}