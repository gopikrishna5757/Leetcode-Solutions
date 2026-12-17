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
    public int[][] spiralMatrix(int m, int n, ListNode head) {
        int[][] a = new int[m][n];
        int c = 0, left = 0, right = n - 1, top = 0, bottom = m - 1;

        while (left <= right&&top<=bottom) {
            for (int i = left; i <= right; i++) {
                if (head != null) {
                    a[top][i] = head.val;
                    head = head.next;
                } else {
                    a[top][i] = -1;
                }

            }
            top++;
            for (int i = top; i <= bottom; i++) {

                if (head != null) {
                    a[i][right] = head.val;
                    head = head.next;
                } else {
                    a[i][right] = -1;
                }
            }
            right--;
            for (int i = right; i >= left&&top<=bottom; i--) {

                if (head != null) {
                    a[bottom][i] = head.val;
                    head = head.next;
                } else {
                    a[bottom][i] = -1;
                }

            }
            bottom--;
            for (int i = bottom; i >= top&&left<=right; i--) {

                if (head != null) {
                    a[i][left] = head.val;
                    head = head.next;
                } else {
                    a[i][left] = -1;
                }
            }
            left++;

        }

        return a;
    }
}
