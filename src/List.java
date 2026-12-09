
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */


public interface List<T>{
  
    public boolean empty ();
    public boolean last ();
    public boolean full ();
    public void findFirst ();
    public void findNext ();	
    public T retrieve ();
    public void update (T val);
    public void insert (T val);
    public void insertAtBegin (T val);
    public void insertBefore (T val);
    public void remove ();
    public int getSize();
}
    

