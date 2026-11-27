class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null) {
            return list2;
        } else if (list2 == null) {
            return list1;
        }

        ListNode mergedList = new ListNode();

        if (list1.val > list2.val) {
            mergedList.val = list2.val;
            list2 = list2.next;
        } else {
            mergedList.val = list1.val;
            list1 = list1.next;
        }

        ListNode curr = mergedList;

        while (list1 != null || list2 != null) {
            if (list1 == null) {
                curr.next = new ListNode(list2.val);
                list2 = list2.next;
            } else if (list2 == null) {
                curr.next = new ListNode(list1.val);
                list1 = list1.next;
            } else if (list1.val > list2.val) {
                curr.next = new ListNode(list2.val);
                list2 = list2.next;
            } else {
                curr.next = new ListNode(list1.val);
                list1 = list1.next;
            }
            curr = curr.next;
        }
        return mergedList;
    }
}