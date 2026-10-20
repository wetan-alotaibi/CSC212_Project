
package com.mycompany.project1;

public class DriverList implements IDriverList {
    
    private Node <IDriver> head ;
    private int size ;
    
    public DriverList () {
        head = null ;
        size = 0 ;
    }
    
    public int size () {
        return size ;
    }
  
    
}
