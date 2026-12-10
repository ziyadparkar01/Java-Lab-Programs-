public class LinkedListFunctions {

  static Node head=null;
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
  public static void add(int val)
  {
    Node newnode=new Node(val);
    if(head==null)
    {
      head=newnode;
      return;
    }
    Node temp=head;
    while(temp.next!=null)
    {
      temp=temp.next;
    }
    temp.next=newnode;
  }
  public static void addat1st(int val)
  {
    Node newnode=new Node(val);
    newnode.next=head;
    head=newnode;
    return;
  }
  public static void addend(int val)
  {
    Node newnode= new Node(val);
    if(head==null)
    {
      head=newnode;
      return ;
    }
    Node temp=head;
    while(temp.next!=null)
    {
      temp=temp.next;
    }
    temp.next=newnode;
 }
 public static void count()
{
  int x=0;
  Node temp=head;
  while(temp!=null)
  {
    x++;
    temp=temp.next;
  }
  System.out.println(x);
}
public static void display()
{
  Node temp=head;
  while(temp!=null)
  {
    System.out.print(temp.val+"-->");
    temp=temp.next;
  }
  System.out.println("null");
}
public static void deleteatpos(int pos)
{
  if(pos==1)
  {
    head=head.next;
    return;
  }
  Node temp=head;
  for(int i=1;i<pos-1;i++)
  {
    temp=temp.next;
  }
  temp.next=temp.next.next;
}
public static void insertAtpos(int val, int pos)
{
  Node newnode=new Node(val);
  if(pos==1)
  {
    newnode.next=head;
    head=newnode;
    return;
  }
  Node temp=head;
  for(int i=1;i<pos-1;i++)
  {
    temp=temp.next;
  }
  newnode.next=temp.next;
  temp.next=newnode;
}
public static void deletealloccurence(int val)
{
  if(head!=null && head.val==val)
  {
    head=head.next;
  }
  Node temp=head;
  while(temp!=null && temp.next!=null)
  {
    if(temp.next.val==val)
    {
      temp.next=temp.next.next;
    }
    else
    {
      temp=temp.next;
    }
  }
}
public static void deleteduplicates()
{
 Node temp=head;
 while(temp!=null && temp.next!=null)
 {
  if(temp.val==temp.next.val)
  {
    temp.next=temp.next.next;
  }
  else{
    temp=temp.next;
  }
 }
}
public static void middle1st()
{
  Node slow=head;
  Node fast=head;
   if(head==null)
    return;

  while(fast!=null && fast.next!=null && fast.next.next!=null){
    slow=slow.next;
    fast=fast.next.next;
  }
  System.out.println(slow.val);
}
public static void Middle2nd()
{
  Node slow=head;
  Node fast=head;
  if(head==null)
  {
    return;
  }
  while(fast!=null && fast.next!=null){
    slow=slow.next;
    fast=fast.next.next;
  }
  System.out.println(slow.val);
}
public static void reverse()
{
  Node prev=null;
  Node temp=head;
  Node next=null;
  while(temp!=null)
  {
    next=temp.next;
    temp.next=prev;
    prev=temp;
    temp=next;
  }
  head=prev;
}
public static void main(String [] args)
{
  add(10);
  add(20);
  add(30);
  display();
  count();
  reverse();
  display();
}
}

