
package com.mycompany.project1;

public class RideList implements IRideList {
    
    private Node <IRide> head ;
    private int size ;
    
    public RideList () {
        head = null ;
        size = 0 ;
    }
    
    public LinkedList <IRide> getAllAlphabetically () {
        
        LinkedList <IRide> newList = new LinkedList <IRide> () ;
        Node <IRide> c = head ;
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
