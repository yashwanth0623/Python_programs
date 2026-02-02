#include <stdio.h>
#include <stdlib.h>

// Definition of a ListNode
struct ListNode {
    int val;
    struct ListNode* next;
};

// Function to insert a new node at the end
struct ListNode* insertNode(struct ListNode* head, int val) {
    struct ListNode* newNode = (struct ListNode*)malloc(sizeof(struct ListNode));
    newNode->val = val;
    newNode->next = NULL;
    if (!head) return newNode;
    struct ListNode* temp = head;
    while (temp->next) temp = temp->next;
    temp->next = newNode;
    return head;
}

// Function to remove the Nth node from the end
struct ListNode* removeNthFromEnd(struct ListNode* head, int n) {
    struct ListNode dummy;
    dummy.next = head;
    struct ListNode* first = &dummy;
    struct ListNode* second = &dummy;
    
    // Move first pointer n+1 steps ahead
    for (int i = 0; i <= n; i++) {
        if (!first) return head;
        first = first->next;
    }
    
    // Move both pointers until first reaches the end
    while (first) {
        first = first->next;
        second = second->next;
    }
    
    // Remove nth node from end
    struct ListNode* toDelete = second->next;
    second->next = second->next->next;
    free(toDelete);
    
    return dummy.next;
}

// Function to print the linked list
void printList(struct ListNode* head) {
    while (head) {
        printf("%d -> ", head->val);
        head = head->next;
    }
    printf("NULL\n");
}

int main() {
    struct ListNode* head = NULL;
    int n, val, count, pos;
    
    printf("Enter number of nodes: ");
    scanf("%d", &count);
    
    printf("Enter the values: ");
    for (int i = 0; i < count; i++) {
        scanf("%d", &val);
        head = insertNode(head, val);
    }
    
    printf("Enter N (position from end to remove): ");
    scanf("%d", &n);
    
    head = removeNthFromEnd(head, n);
    printf("Updated Linked List: ");
    printList(head);
    
    return 0;
}