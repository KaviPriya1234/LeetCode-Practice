struct ListNode* rev(struct ListNode* h){
    struct ListNode *p=0,*n;
    while(h){ n=h->next; h->next=p; p=h; h=n; }
    return p;
}

bool isPalindrome(struct ListNode* h){
    struct ListNode *s=h,*f=h;
    while(f->next&&f->next->next){ s=s->next; f=f->next->next; }
    struct ListNode *p1=h,*p2=rev(s->next);
    while(p2){ if(p1->val!=p2->val) return 0; p1=p1->next; p2=p2->next; }
    return 1;
}
