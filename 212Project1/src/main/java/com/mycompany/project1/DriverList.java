
package com.mycompany.project1;

public class DriverList implements IDriverList {
    
    private Node <IDriver> head ;
    private int size ;
    
    public DriverList () {
        head = null ;
        size = 0 ;
    }
    
    public LinkedList <IDriver> getAll () { 
            
        LinkedList <IDriver> newList = new LinkedList <IDriver> () ;
        Node <IDriver> c = head ;
        while ( c != null ) {
            newList.insert ( c.data ) ;
            c = c.next ;
        }
        
        return newList ;
        
    }
    
    public int size () {
        return size ;
    }
  
    
}
