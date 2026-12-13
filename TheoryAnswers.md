# Theory Answers

## Binary Search Tree

**Why does an inorder traversal of a BST return sorted results?**

Inorder traversal visits the left subtree, then the node, then the right subtree. In my tree, everything on the left of a node has a lower priority and everything on the right has a higher or equal priority. So at every node, the smaller values are printed first, then the node, then the bigger values. That gives the priorities in order from lowest to highest.

**What happens if you insert values in order (1, 2, 3, 4, 5)? How does this affect performance?**

Each new value is bigger than the last, so it always goes to the right. The tree becomes one long line, like a linked list. Its height becomes 5 instead of about 3. Insert, search, and finding the highest all have to walk the whole line, so they become O(n) instead of O(log n).

**What is the difference between average and worst-case time complexity for a BST?**

- **Average case:** O(log n). When values arrive in a mixed order, the tree stays fairly balanced, so each step cuts the remaining nodes roughly in half.
- **Worst case:** O(n). When values arrive already sorted (or reverse sorted), the tree turns into a line and every operation has to visit every node.

**Where would you place duplicate priority values? Explain your choice.**

Duplicates go to the **right**. The rule in my `insert` is: lower priority goes left, and everything else (higher or equal) goes right. This keeps the rule simple, and the inorder traversal still comes out sorted. Orders with the same priority also come out in the order they were added, so an older order with the same priority comes first.

## Sorting Algorithm (Insertion Sort)

**Explain how your sorting algorithm works step by step using a small example.**

Insertion sort builds a sorted section at the start of the list, one item at a time. It takes the next item and shifts bigger items one spot to the right until it finds where the item belongs.

Example: sorting by price `[12.99, 3.50, 25.00]`

1. Start with `12.99`. A list of one item is already sorted.
2. Take `3.50`. `12.99` is bigger, so shift it right. Put `3.50` in the first spot: `[3.50, 12.99, 25.00]`.
3. Take `25.00`. `12.99` is smaller, so nothing moves: `[3.50, 12.99, 25.00]`.
4. Done. The list is sorted lowest to highest.

**What is the time complexity of your algorithm?**

- Worst and average case: O(n²)
- Best case: O(n), when the list is already sorted, because nothing needs to shift.

**When would your sorting algorithm perform well?**

It performs well on small lists and on lists that are already almost sorted. In both cases, very few items need to move.

**Why is your sorting algorithm ideal or not ideal for very large datasets?**

It is not ideal. The number of comparisons and shifts grows with n². Doubling the list makes the work about four times bigger. For very large datasets, a faster algorithm like merge sort (O(n log n)) or sorting in the database with `ORDER BY` would be a better choice.

## System Design

**Why might you choose to sort data in your application instead of the database?**

Sorting in the application lets me use my own sorting logic and sort data that is already loaded, without sending a new query to the database for every sort option. It also works on values the database doesn't store, like calculated fields. For this project, it shows the sorting algorithm working. With very large amounts of data, sorting in the database would usually be faster.

**What is one advantage of using a BST in this system?**

The highest and lowest priority orders can be found by following one edge of the tree (all the way right or all the way left) instead of checking every order. The inorder traversal also gives orders sorted by priority without running a separate sort.

**What is one limitation of your current design?**

The tree is not self-balancing. Priority only has 10 possible values (1–10), so there will be many duplicates, and they all go right. With many orders, the tree can turn into long chains, and operations slow down toward O(n). A self-balancing tree (like a red-black tree) would fix this.

## AI Use

I used GitHub Copilot in VS Code during this project. It helped with:

- **Planning:** breaking the project into steps (setup, entities, sorting, BST, tests).
- **Project setup:** adding the Spring Boot dependencies to `pom.xml`, setting up the main application class. 
- **Code:** Walking though each step together. Helping me get started on some code. Helping me when stuck by giving me the code. Talking through the why and how when needed.
- **Debugging:**
  - Finding that port 8080 was taken by my Watch Party app's Docker container, so this app uses port 8081.
  - Finding that a 404 on `POST /orders` was caused by using a customer ID that didn't exist.
  - Finding that a 400 on `POST /customers` was caused by sending a list `[ ]` instead of one customer object.
- **This document:** cleaning up my grammar, claryifying wording, and checking for accuracy


