
// Java Program to Implement Generic Linked List
/*************************************************************************
* Project 1 for CSCI 271-001 Spring 2026
*
* Author: Matthew Scarborough 
* OS: Windows 11
* Compiler: javac 25.0.1
* Date: April 10, 2026
*
* Purpose
* This programs purpose is to demonstrate implementation of a generic linked list in Java. It includes a Node class to represent each node in the list and a List class to manage the linked list operations. The program provides various methods to manipulate the list, such as adding, removing, and displaying items, as well as sorting and splitting the list. The main method provides a menu-driven interface for users to interact with the linked list.
*
*************************************************************************/
/*******************************************************************
* I declare and confirm the following:
* - I have not discussed this program code with anyone other than my
* instructor or the teaching assistants assigned to this course.
* - I have not used programming code obtained from someone else,
* or any unauthorised sources, including the Internet, either
* modified or unmodified.
* - If any source code or documentation used in my program was
* obtained from other sources, like a text book or course notes,
* I have clearly indicated that with a proper citation in the
* comments of my program.
* - I have not designed this program in such a way as to defeat or
* interfere with the normal operation of the supplied grading code.
*
* <Student's Name> Matthew Scarborough 
*
********************************************************************/
// Importing all input output classes
import java.io.*;
import java.util.Scanner;

// Node Class: (Generic Node class for LinkedList)
class Node<T> {
  private T element; // Data element to sore an item
  private Node<T> next; // a reference to the next Node

  /*****************************Node****************************
  * Description: Constructor that creates a node with the given element.
  *
  * Parameters: item - value stored in this node.
  *
  * Pre: item is initialized before calling the constructor.
  *
  * Post: A new node is created with element = item and next = null.
  *
  * Returns: No return value.
  *
  * Called by: addLast, insertSorted, addFront, addAt.
  * Calls: None.
  ************************************************************************/
  Node(T item) {
    this.element = item; // "this" refers to current object itself
    this.next = null;
  }

  /*****************************setNext****************************
  * Description: Updates the next reference of the current node.
  *
  * Parameters: n - node to be linked as the next node.
  *
  * Pre: Current node exists; n may be null.
  *
  * Post: this.next points to n.
  *
  * Returns: No return value.
  *
  * Called by: addLast, insertSorted, InsertionSort, addFront, addAt,
  * removeLast, splitAt, removeAt, removeFront.
  * Calls: None.
  ************************************************************************/
  void setNext(Node<T> n){ // set the private memeber
    this.next = n;
  }

  /*****************************getNext****************************
  * Description: Returns the next node reference.
  *
  * Parameters: None.
  *
  * Pre: Current node exists.
  *
  * Post: Node is unchanged.
  *
  * Returns: Reference to the next node, or null.
  *
  * Called by: addLast, insertSorted, InsertionSort, addAt, displayAll,
  * removeLast, splitAt, copy, removeAt, removeFront, getAt.
  * Calls: None.
  ************************************************************************/
  Node<T> getNext(){ //get the private member
    return this.next;
  }

  /*****************************setElement****************************
  * Description: Replaces the value stored in the current node.
  *
  * Parameters: item - new value to store.
  *
  * Pre: Current node exists; item is initialized.
  *
  * Post: this.element is updated to item.
  *
  * Returns: No return value.
  *
  * Called by: Not currently called in this program.
  * Calls: None.
  ************************************************************************/
  void setElement(T item){ // set the private memeber
    this.element = item;
  }

  /*****************************getElement****************************
  * Description: Returns the value stored in the current node.
  *
  * Parameters: None.
  *
  * Pre: Current node exists.
  *
  * Post: Node is unchanged.
  *
  * Returns: Element value of this node.
  *
  * Called by: displayRecursively, insertSorted, InsertionSort, displayAll,
  * copy, getAt.
  * Calls: None.
  ************************************************************************/
  T getElement(){ //get the private member
    return this.element;
  }

  /*****************************displayRecursively****************************
  * Description: Recursively prints this node and all following nodes.
  *
  * Parameters: None.
  *
  * Pre: Current node exists and is part of a list.
  *
  * Post: Node values from this node onward are printed.
  *
  * Returns: No return value.
  *
  * Called by: displayRecursively (List), displayRecursively (Node).
  * Calls: getElement, displayRecursively (Node).
  ************************************************************************/
  public void displayRecursively(){ // display Node recursively
    System.out.print(this.getElement());
    if (this.next != null){
      System.out.print(" , ");
      this.next.displayRecursively();
    } else {
      System.out.println("] ");
    }
  }
}

// List Class: ( Generic LinkedList class)
class List<T extends Comparable<? super T>> {

  // Generic Node instance
  private Node<T> head;
  private int size; // store the size of the list

  /*****************************List****************************
  * Description: Default constructor that creates an empty linked list.
  *
  * Parameters: None.
  *
  * Pre: None.
  *
  * Post: head is null and size is 0.
  *
  * Returns: No return value.
  *
  * Called by: main, splitAt, copy.
  * Calls: None.
  ************************************************************************/
  List(){ // Default constructor
    this.head = null; // a reference ot the head node
    this.size = 0;    // maintain the size of the list
  } 

  /*****************************isEmpty****************************
  * Description: Checks whether the linked list has no nodes.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: List is unchanged.
  *
  * Returns: true if head is null; otherwise false.
  *
  * Called by: insertSorted, InsertionSort, displayAll, displayRecursively,
  * removeLast, splitAt, removeAt, removeFront, main.
  * Calls: None.
  ************************************************************************/
  boolean isEmpty(){ // a method to check if the List is empty
    return (this.head == null);
  }
  

  /*****************************addLast****************************
  * Description: Appends a new node containing item to the end of the list.
  *
  * Parameters: item - value to append.
  *
  * Pre: List exists and item is initialized.
  *
  * Post: A node containing item is added at the back and size increases by 1.
  *
  * Returns: No return value.
  *
  * Called by: main, copy.
  * Calls: Node, getNext, setNext.
  ************************************************************************/
  void addLast(T item) { // add a Node containing item at the end of List
    Node<T> newNode = new Node<>(item); // create a new Node with the given item

    if(this.head == null){ // Check if the head 
      head = newNode;
    } else {
      Node<T> temp = this.head; // create a temporary reference to the first node in the list

      while (temp.getNext() != null) { // move the reference to the last node
        temp = temp.getNext();
      }
      temp.setNext(newNode); // link the last node to the new node referenced by newNode 
    }
    this.size++; // update the size of the list
  }
  /*****************************insertSorted****************************
  * Description: Inserts item into its correct position in sorted order.
  *
  * Parameters: item - value to insert.
  *
  * Pre: List is sorted in nondecreasing order.
  *
  * Post: item is inserted and sorted order is maintained; size increases by 1.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: Node, isEmpty, getElement, getNext, setNext.
  ************************************************************************/
  void insertSorted(T item){
    Node<T> newNode = new Node<>(item); // create a new Node with the given item

    if (this.isEmpty()) { // if the list is empty, insert the new node as the head
      this.head = newNode; // update the head reference to point to the new node 
      this.size++; // increment the size of the list 
      return;
    }

    if (item.compareTo(this.head.getElement()) <= 0){ // if the new item is less than or equal to the head element, insert the new node at the front of the list
      newNode.setNext(this.head);// link the new node to the current head node
      this.head = newNode; // update the head reference to point to the new node 
      this.size++; // increment the size of the list 
      return;
    }

    Node<T> temp = this.head;
    while (temp.getNext() != null && item.compareTo(temp.getNext().getElement()) > 0){
      temp = temp.getNext();
    }
    
    newNode.setNext(temp.getNext());
    temp.setNext(newNode);
    this.size++;
  }

  /*****************************InsertionSort****************************
  * Description: Sorts the entire linked list using insertion sort.
  *
  * Parameters: None.
  *
  * Pre: Elements stored in the list implement Comparable.
  *
  * Post: List nodes are rearranged into nondecreasing sorted order.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, getNext, getElement, setNext.
  ************************************************************************/
  void InsertionSort(){
    if (this.isEmpty() || this.head.getNext() == null) {
      return; // list is already sorted
    }

    Node<T> sortedHead = null;
    Node<T> current = this.head;

    while (current != null) {
      Node<T> next = current.getNext();

      if (sortedHead == null || current.getElement().compareTo(sortedHead.getElement()) <= 0) {
        current.setNext(sortedHead);
        sortedHead = current;
      } else {
        Node<T> scan = sortedHead;
        while (scan.getNext() != null && scan.getNext().getElement().compareTo(current.getElement()) < 0) {
          scan = scan.getNext();
        }
        current.setNext(scan.getNext());
        scan.setNext(current);
      }

      current = next;
    }

    this.head = sortedHead;
  }


  /*****************************addFront****************************
  * Description: Inserts a new node containing item at the front of the list.
  *
  * Parameters: item - value to insert.
  *
  * Pre: List exists and item is initialized.
  *
  * Post: item becomes the first node and size increases by 1.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: Node, setNext.
  ************************************************************************/
  void addFront(T item){ //a method to add an item at the front of the list
    Node<T> newNode = new Node<>(item); // create a new Node with the given item
    newNode.setNext(this.head);
    this.head = newNode;
    this.size++;
    System.out.println("new node added at front !");
  }

  /*****************************addAt****************************
  * Description: Inserts item at a specific valid index in the list.
  *
  * Parameters: index - insertion position; item - value to insert.
  *
  * Pre: 0 <= index < size for insertion in this implementation.
  *
  * Post: If index is valid, item is inserted and size increases by 1;
  * otherwise the list remains unchanged.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: Node, getNext, setNext.
  ************************************************************************/
  void addAt (int index, T item) { // add item in a new Node at index position

    // Checking if position is valid
    if (index < 0 || index >= this.size ) {
      System.out.println("index is out of bound !");
    } else {
      Node<T> newNode = new Node<>(item); // create a new Node with the given item

      int count = 0;  // start a counter
      Node<T> temp = head; // create a temporary Node reference
      while(temp != null && count < index-1){ // move to index position
        count++;
        temp = temp.getNext();
      }
      if(index >0){
        newNode.setNext(temp.getNext());
        temp.setNext(newNode);
      }else if( index == 0) {
        newNode.setNext(this.head);
        this.head = newNode;
      }
      this.size++;
      System.out.println("new node added at index "+ index);
    }
  }

  /*****************************size****************************
  * Description: Returns the current number of elements in the list.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: List is unchanged.
  *
  * Returns: The integer size of the list.
  *
  * Called by: Not currently called in main.
  * Calls: None.
  ************************************************************************/
  public int size(){ // a method to return the number of elements in the lsit
    return this.size;
  }

  /*****************************displayAll****************************
  * Description: Prints all list elements iteratively from head to tail.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: List contents are displayed; list structure is unchanged.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, getElement, getNext.
  ************************************************************************/
  public void displayAll(){ // Method to display the LinkedList

    System.out.println("displayAll():");
    System.out.println("____________List of "+this.size+" items________________");

    if (this.isEmpty()){
      System.out.println("The list is empty ...! ");
    } else {
      Node<T> temp = this.head;
      System.out.print("[ ");
      while(temp != null){
        System.out.print(temp.getElement());
        if(temp.getNext() == null)
          System.out.println("] ");
        else
          System.out.print(" , ");
        temp = temp.getNext();
      }
    }  
    System.out.println();
  }

  /*****************************displayRecursively****************************
  * Description: Prints all list elements recursively starting at head.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: List contents are displayed recursively; list is unchanged.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, displayRecursively (Node).
  ************************************************************************/
  public void displayRecursively(){
    System.out.println("displayRecursively():");
    System.out.println("____________List of "+this.size+" items________________");
    if (this.isEmpty()){
      System.out.println("The list is empty ...! ");
    } else {
      System.out.print("[ ");
      this.head.displayRecursively();
    }
    System.out.println();
  }

  /*****************************removeLast****************************
  * Description: Removes the last node from the list.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: If list is not empty, last node is removed and size decreases by 1.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, getNext, setNext.
  ************************************************************************/
  public void removeLast(){
    if(this.isEmpty()){
      System.out.println("The list is empty !");
    } else if(this.head.getNext() == null){
      this.head = null;
      this.size--;    // update the size
      System.out.println("last item removed");
    } else {
      Node<T> temp = this.head;
      
      while((temp.getNext() != null) && (temp.getNext().getNext() != null)){
        temp = temp.getNext();
      }
      temp.setNext(null);
      temp = null;
      this.size--;        // update teh size
      System.out.println("last item removed");
    }
  }

  /*****************************splitAt****************************
  * Description: Splits the list at index and returns the right part.
  *
  * Parameters: index - split position.
  *
  * Pre: 0 <= index < size and list is initialized.
  *
  * Post: Current list keeps nodes [0..index-1]; returned list gets nodes
  * from index onward. If invalid, returns an empty list.
  *
  * Returns: A new List containing the right side after the split.
  *
  * Called by: main.
  * Calls: List, isEmpty, getNext, setNext.
  ************************************************************************/
   public List<T> splitAt(int index){ 
    List<T> newList = new List<>();

    if(this.isEmpty()){
      System.out.println("The list is empty !");
      return newList;
    }

    if(index < 0 || index >= this.size){
      System.out.println("index is out of bound !");
      return newList;
    }

    if(index == 0){
      newList.head = this.head;
      newList.size = this.size;
      this.head = null;
      this.size = 0;
      System.out.println("The list is split at index " + index);
      return newList;
    }

    int count = 0;
    Node<T> temp = this.head;
    while(count < index - 1){
      count++;
      temp = temp.getNext();
    }

    newList.head = temp.getNext();
    newList.size = this.size - index;
    temp.setNext(null);
    this.size = index;
    System.out.println("The list is split at index " + index);
    return newList;
  }

  /*****************************copy****************************
  * Description: Creates a shallow copy of element values in a new list.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: Returned list contains elements in the same order; original list
  * is unchanged.
  *
  * Returns: A new List with copied element references/values.
  *
  * Called by: main.
  * Calls: List, addLast, getElement, getNext.
  ************************************************************************/
  public List<T> copy(){
    List<T> copyList = new List<>();
    Node<T> temp = this.head;
    while(temp != null){
      copyList.addLast(temp.getElement());
      temp = temp.getNext();
    }
    return copyList;
  } 




  /*****************************removeAt****************************
  * Description: Removes the node at the specified valid index.
  *
  * Parameters: index - position of node to remove.
  *
  * Pre: List is initialized and 0 <= index < size.
  *
  * Post: If valid, the indexed node is removed and size decreases by 1;
  * otherwise list remains unchanged.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, getNext, setNext.
  ************************************************************************/
  public void removeAt(int index){
    if(this.isEmpty()){ // check the empty list
      System.out.println("The list is empty !");
    } else if(index >= this.size || index < 0){ // check index is valid
      System.out.println("index is out of bound !");
    } else if (index == 0){ // remove the first Node
      this.head = this.head.getNext();
      this.size--;
      System.out.println("item is removed at index "+index);
    } else{ // remove other than the first node
      int count = 0;
      Node<T> temp = this.head;

      while(count < index-1){ // search for the node at position index
        count++;
        temp = temp.getNext();
      }

      Node<T> pNode = temp.getNext(); // hold on to that node temporarily 
      temp.setNext(pNode.getNext());  // hold on to that node temporarily 
      pNode.setNext(null);            // disconnect that node form the list
      this.size--;                    // update the size
      System.out.println("item is removed at index "+index);
    }
  }

  /*****************************removeFront****************************
  * Description: Removes the first node from the list.
  *
  * Parameters: None.
  *
  * Pre: List object exists.
  *
  * Post: If list is not empty, head is removed and size decreases by 1.
  *
  * Returns: No return value.
  *
  * Called by: main.
  * Calls: isEmpty, getNext, setNext.
  ************************************************************************/
  public void removeFront(){
    if(this.isEmpty()){
      System.out.println("The list is empty !");
    }else{
      Node<T> temp = this.head;
      this.head = this.head.getNext();
      temp.setNext(null);
      this.size--;
      System.out.println("front item removed");
    }
  }

  /*****************************getAt****************************
  * Description: Retrieves the element stored at the specified index.
  *
  * Parameters: index - position to read.
  *
  * Pre: List is initialized and 0 <= index < size.
  *
  * Post: List is unchanged.
  *
  * Returns: Element at index if valid; otherwise null.
  *
  * Called by: main.
  * Calls: isEmpty, getElement, getNext.
  ************************************************************************/
  T getAt(int index){
    T res = null;
    if (this.isEmpty()){
      System.out.println("The list is empty !");
    } else if (index >= this.size || index < 0){
      System.out.println("index is out of bound !");
    } else if (index == 0) {
      res = this.head.getElement();
    } else {
      int count = 0;
      Node<T> temp = this.head;

      while(count++ != index){ // search for the node at position index
        temp = temp.getNext();
      }
      res = temp.getElement();
    }
    return res;
  }


}

// The class for the Main Program
public class assignment5 {

  /*****************************main****************************
  * Description: Runs the menu-driven user interface for linked list operations.
  *
  * Parameters: args - command line arguments (not used).
  *
  * Pre: Program is started and standard input is available.
  *
  * Post: User-selected list operations are executed until exit is chosen.
  *
  * Returns: No return value.
  *
  * Called by: Java runtime.
  * Calls: addLast, addFront, addAt, displayAll, displayRecursively, getAt,
  * removeLast, removeFront, removeAt, insertSorted, splitAt, copy,
  * InsertionSort, isEmpty.
  ************************************************************************/
  public static void main(String[] args) { // The main() method

    List<Integer> list = new List<>();
    Integer ch, item, index;
    boolean quit = false;

    Scanner sc = new Scanner(System.in);

    do{
  
      System.out.println( "____________Main Menu_____________________");
      System.out.println( "select option :");
      System.out.println( "1: insert back");
      System.out.println( "2: insert front");
      System.out.println( "3: insert at index");
      System.out.println( "4: display items");
      System.out.println( "5: get item at index");
      System.out.println( "6: delete back");
      System.out.println( "7: delete front");
      System.out.println( "8: delete at index");
      System.out.println( "88: split list at index");
      System.out.println("11: insert item in sorted order");
      System.out.println("99: insertion sort");
      System.out.println( "9: exit");
      ch = sc.nextInt();

      switch (ch) {
        case 1:
          System.out.println( "enter item to insert:");
          item = sc.nextInt(); // read in an integer
          list.addLast(item);
          break;
        case 2:
          System.out.println( "enter item to insert:");
          item = sc.nextInt(); // read in an integer
          list.addFront(item);
          break;
        case 3:
          System.out.println( "enter item to insert:");
          item = sc.nextInt(); // read in an integer
          System.out.println( "enter index:");
          index = sc.nextInt(); // read in an integer
          list.addAt(index, item);
          break;
        case 4:
          list.displayAll();
          list.displayRecursively();
          break;
        case 5:
          System.out.println( "enter index:");
          index = sc.nextInt();
          System.out.println( "item at index:"+index+" is: "+list.getAt(index));
          break;
        case 6:
          list.removeLast();
          break;
        case 7:
          list.removeFront();
          break;
        case 8:
          System.out.println( "enter index:");
          index = sc.nextInt();
          list.removeAt(index);
          break;
        case 11:
          System.out.println("Enter item to insert:");
          item = sc.nextInt();
          list.insertSorted(item);
          break;
        case 88:
          List<Integer> originalList = list.copy();
          System.out.println( "enter index:");
          index = sc.nextInt();
          List<Integer> newList = list.splitAt(index);
          System.out.println("Original list L before split:");
          originalList.displayAll();
          System.out.println("Modified list L (left part):");
          list.displayAll();
          System.out.println("New list NL (right part):");
          newList.displayAll();
          break;
        case 99:
          if (list.isEmpty()){
            System.out.println("an empty list cannot be sorted !");
          } else {
            list.InsertionSort();
          }
          break;
        case 9:
          quit = true;
          break;
        default:
          System.out.println( "invalid selection");
      }
    } while(!quit);
  }
}
