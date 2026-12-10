
public class ProgramAll
{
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

    // 1. Add a node
    public static void Add(int val)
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

    // 2. Display the list
    public static void display()
    {
        Node temp=head;

        while(temp!=null)
        {
            System.out.print(temp.val+"->");
            temp=temp.next;
        }

        System.out.println("null");
    }

    // 3. Count nodes
    public static int count()
    {
        int n=0;
        Node temp=head;

        while(temp!=null)
        {
            n++;
            temp=temp.next;
        }

        return n;
    }

    // 4. Search an element
    public static void Search(int x)
    {
        Node temp=head;

        while(temp!=null)
        {
            if(temp.val==x)
            {
                System.out.println("found");
                return;
            }

            temp=temp.next;
        }

        System.out.println("not found");
    }

    // 5. Insert at beginning
    public static void Addat1st(int val)
    {
        Node newnode=new Node(val);
        newnode.next=head;
        head=newnode;
    }

    // 6. Insert at end
    public static void Addatend(int val)
    {
        Add(val);
    }

    // 7. Insert at a given position
    public static void inserAtpost(int val,int pos)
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

    // 8. Delete at a given position
    public static void DeleteAtpos(int pos)
    {
        if(head==null)
            return;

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

    // 9. Delete all occurrences of a value
    public static void deleteallocc(int x)
    {
        while(head!=null && head.val==x)
        {
            head=head.next;
        }

        Node temp=head;

        while(temp!=null && temp.next!=null)
        {
            if(temp.next.val==x)
            {
                temp.next=temp.next.next;
            }
            else
            {
                temp=temp.next;
            }
        }
    }

    // 10. Find middle node
    public static void middle()
    {
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        if(slow!=null)
            System.out.println(slow.val);
    }

    // 11. Reverse the linked list
    public static void reverse()
    {
        Node prev=null;
        Node current=head;
        Node next=null;

        while(current!=null)
        {
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }

        head=prev;
    }

    // 12. Remove duplicates from a sorted list
    public static void removeDuplicates()
    {
        Node temp=head;

        while(temp!=null && temp.next!=null)
        {
            if(temp.val==temp.next.val)
            {
                temp.next=temp.next.next;
            }
            else
            {
                temp=temp.next;
            }
        }
    }

    // 13. Merge two sorted linked lists
    public static Node merge(Node head1,Node head2)
    {
        Node head3=null;
        Node tail=null;
        Node selected;

        while(head1!=null && head2!=null)
        {
            if(head1.val<head2.val)
            {
                selected=head1;
                head1=head1.next;
            }
            else
            {
                selected=head2;
                head2=head2.next;
            }

            if(head3==null)
            {
                head3=selected;
                tail=selected;
            }
            else
            {
                tail.next=selected;
                tail=selected;
            }
        }

        if(head3==null)
            return head1!=null ? head1 : head2;

        if(head1!=null)
            tail.next=head1;
        else
            tail.next=head2;

        return head3;
    }

    // 14. Find kth node from the end
    public static void kthFromEnd(int k)
    {
        Node slow=head;
        Node fast=head;

        for(int i=0;i<k;i++)
        {
            if(fast==null)
                return;

            fast=fast.next;
        }

        while(fast!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }

        if(slow!=null)
            System.out.println(slow.val);
    }

    // 15. Remove kth node from the end
    public static void removeKthFromEnd(int k)
    {
        Node slow=head;
        Node fast=head;

        for(int i=0;i<k;i++)
        {
            if(fast==null)
                return;

            fast=fast.next;
        }

        if(fast==null)
        {
            head=head.next;
            return;
        }

        while(fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next;
        }

        slow.next=slow.next.next;
    }

    // 16. Check if list is palindrome
    public static boolean isPalindrome()
    {
        if(head==null || head.next==null)
            return true;

        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;
        }

        Node prev=null;
        Node current=slow;
        Node next=null;

        while(current!=null)
        {
            next=current.next;
            current.next=prev;
            prev=current;
            current=next;
        }

        Node first=head;
        Node second=prev;

        while(second!=null)
        {
            if(first.val!=second.val)
                return false;

            first=first.next;
            second=second.next;
        }

        return true;
    }

    // 17. Detect a cycle
    public static boolean hasCycle()
    {
        Node slow=head;
        Node fast=head;

        while(fast!=null && fast.next!=null)
        {
            slow=slow.next;
            fast=fast.next.next;

            if(slow==fast)
                return true;
        }

        return false;
    }

    // 18. Separate odd and even positioned nodes
    public static void oddEven()
    {
        if(head==null || head.next==null)
            return;

        Node odd=head;
        Node even=head.next;
        Node evenhead=even;

        while(even!=null && even.next!=null)
        {
            odd.next=even.next;
            odd=odd.next;

            even.next=odd.next;
            even=even.next;
        }

        odd.next=evenhead;
    }

    // 19. Rotate list right by k positions
    public static void rotateRight(int k)
    {
        if(head==null || head.next==null || k==0)
            return;

        int n=count();
        k=k%n;

        if(k==0)
            return;

        Node temp=head;

        while(temp.next!=null)
        {
            temp=temp.next;
        }

        temp.next=head;

        int steps=n-k;
        Node newtail=head;

        for(int i=1;i<steps;i++)
        {
            newtail=newtail.next;
        }

        head=newtail.next;
        newtail.next=null;
    }

    // 20. Swap nodes in pairs
    public static void swapPairs()
    {
        if(head==null || head.next==null)
            return;

        Node dummy=new Node(0);
        dummy.next=head;

        Node temp=dummy;

        while(temp.next!=null && temp.next.next!=null)
        {
            Node first=temp.next;
            Node second=first.next;

            first.next=second.next;
            second.next=first;
            temp.next=second;

            temp=first;
        }

        head=dummy.next;
    }

    public static void main(String[] args)
    {
        Add(10);
        Add(20);
        Add(30);
        Add(40);

        display();
    }
}
