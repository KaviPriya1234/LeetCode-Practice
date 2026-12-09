struct ListNode* reverseList(struct ListNode* head) {
    struct ListNode *prev = 0, *cur = head, *next;
    while (cur) {
        next = cur->next;
        cur->next = prev;
        prev = cur;
        cur = next;
    }
    return prev;
}