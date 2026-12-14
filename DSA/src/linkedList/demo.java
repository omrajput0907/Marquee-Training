package linkedList;

/**
 * @author omraj
 **/

class Node{
    int data;
    Node next;
    Node(int val){
        data=val;
        next=null;
    }
    Node(int val,Node next){
        data=val;
        this.next= next;
    }
}

public class demo {
    public static void main(String[] args) {
        int[] nums={1,2,3,4};
        Node head=new Node(nums[0]);
        Node temp=head;

        for(int i=1;i<nums.length;i++){
            Node newNode=new Node(nums[i]);
            temp.next=newNode;
            temp=temp.next;
        }

    }
}
