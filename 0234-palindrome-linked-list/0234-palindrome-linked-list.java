/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public boolean isPalindrome(ListNode head) {
        ListNode reversed=reverse(head);
        while(head!=null && reversed!=null){
            if(head.val!=reversed.val){
                return false;
            }
            head=head.next;
            reversed=reversed.next;
        }
        return true;
        
    }
    static ListNode reverse(ListNode head){
        ListNode temp=head;
        ListNode rh=null;
        while(temp!=null){
            ListNode t = new ListNode(temp.val);
            temp=temp.next;
            t.next=rh;
            rh=t;
        }

        return rh;
    }
}