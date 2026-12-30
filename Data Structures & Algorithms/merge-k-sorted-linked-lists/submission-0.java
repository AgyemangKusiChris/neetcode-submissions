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
        public ListNode mergeKLists(ListNode[] lists) {
                if (lists == null || lists.length == 0) {
                            return null;
                                    }

                                            int gap = 1;
                                                    while (gap < lists.length) {
                                                                for (int i = 0; i + gap < lists.length; i += gap * 2) {
                                                                                lists[i] = mergeTwo(lists[i], lists[i + gap]);
                                                                                            }
                                                                                                        gap *= 2;
                                                                                                                }

                                                                                                                        return lists[0];
                                                                                                                            }

                                                                                                                                private ListNode mergeTwo(ListNode a, ListNode b) {
                                                                                                                                        ListNode dummy = new ListNode();
                                                                                                                                                ListNode tail = dummy;

                                                                                                                                                        while (a != null && b != null) {
                                                                                                                                                                    if (a.val <= b.val) {
                                                                                                                                                                                    tail.next = a;
                                                                                                                                                                                                    a = a.next;
                                                                                                                                                                                                                } else {
                                                                                                                                                                                                                                tail.next = b;
                                                                                                                                                                                                                                                b = b.next;
                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                        tail = tail.next;
                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                        if (a != null) {
                                                                                                                                                                                                                                                                                                    tail.next = a;
                                                                                                                                                                                                                                                                                                            } else {
                                                                                                                                                                                                                                                                                                                        tail.next = b;
                                                                                                                                                                                                                                                                                                                                }

                                                                                                                                                                                                                                                                                                                                        return dummy.next;
                                                                                                                                                                                                                                                                                                                                            }
                                                                                                                                                                                                                                                                                                                                            }
