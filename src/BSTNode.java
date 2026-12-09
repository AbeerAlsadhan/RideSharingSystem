/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class BSTNode<K extends Comparable<K>, T> {
    public K key;
    public T data;
    public BSTNode<K,T> left, right;
    
    public BSTNode(K k, T d) {
     key = k;
     data = d;
     left = right = null; 
     }
}
