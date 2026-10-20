
package com.mycompany.project1;

public class RideList implements IRideList {
    
    private Node <IRide> head ;
    private int size ;
    
    public RideList () {
        head = null ;
        size = 0 ;
    }
    
    public int size () {
        return size ;
    }
    
}
