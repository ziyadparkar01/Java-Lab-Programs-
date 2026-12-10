import java.util.*;
public class Program6 {
    public static class Node
    {
        int val;
        Node next;
        Node(int val)
        {
            this.val=val;
            this.next=null;
        }
    }
        public static void main(String[] args) {
            Scanner sc=new Scanner(System.in);
            Node node1=new Node(1);
            Node node2=new Node(2);
            Node node3=new Node(3);
            Node node4=new Node(4);
            int x=sc.nextInt();
            int pos=sc.nextInt();
            Node newnode=new Node(x);
            node1.next=node2;
            node2.next=node3;
            node3.next=node4;
            Node temp=node1;
            temp=node1;
            for(int i=1;i<pos-1;i++)
        {
            temp=temp.next;
        }

        newnode.next=temp.next;
        temp.next=newnode;

        temp = node1;
        while(temp!=null)
        {
            System.out.println(temp.val);
            temp=temp.next;
        }

            
        }
    }

