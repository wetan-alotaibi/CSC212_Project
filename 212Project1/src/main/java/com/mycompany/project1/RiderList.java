
package com.mycompany.project1;

public class RiderList implements IRiderList {
    
    private Node <IRider> head ;
    private int size ;
    
    public RiderList () {
        head = null ;
        size = 0 ;
    }

    public boolean add ( IRider rider ) {
        Node <IRider> temp = new Node <IRider> ( rider ) ;
        if ( head == null || rider.compareTo(head.data) < 0 ) {
            temp.next = head ;
            head = temp ;
            size ++ ;
            return true ;
        }
        Node <IRider> p = head ;
       while ( p.next != null && p.data.compareTo(rider) < 0 )
           p = p.next ;
       
        if ( p.data.compareTo(rider) == 0 || (p.next != null && p.next.data.compareTo(rider) == 0 ))
            return false ;
        
        temp.next = p.next ;
        p.next = temp ;
        size ++ ;
        return true ;
    }

    public IRider findById (int riderId) {
        Node <IRider> p = head ;
        while ( p!= null ) {
            if ( p.data.getId() == riderId )
                return p.data ;
            p = p.next ;
        }
        return null ;
    }
    
    public LinkedList<IRider> findByName (String fullName) {
        LinkedList <IRider> result = new LinkedList <IRider> () ;
        Node <IRider> p = head ;
        while ( p!= null ) {
            if ( p.data.getName().equals(fullName))
                result.insert (p.data) ;
            p = p.next ;
        }
        
        return result ;
    }
    
    public IRider findByEmail(String email) {
        Node <IRider> p = head ;
        while ( p!= null ) {
            if ( p.data.getEmail().equalsIgnoreCase(email) )
                return p.data ;
            p = p.next ;
        }
        return null ;
    }
    
    public LinkedList<IRider> findByHomeCity(String homeCity) {
        LinkedList <IRider> result = new LinkedList <IRider> () ;
        Node <IRider> p = head ;
        while ( p!= null ) {
            if ( p.data.getHomeCity().equals(homeCity))
                result.insert (p.data) ;
            p = p.next ;
        }
        
        return result ;
    }
    
    
    public LinkedList <IRider> getAll () {
        
        LinkedList <IRider> result = new LinkedList <IRider> () ;
        Node <IRider> p = head ;
        while ( p != null ) {
            result.insert ( p.data ) ;
            p = p.next ;
        }
        
        return result ;

    }

    
    public boolean removeById(int riderId) {
        if ( head == null ) 
            return false ;
        if ( head.data.getId() == riderId ) {
            head = head.next ;
            size -- ;
            return true ;
        }
        Node <IRider> p = head ;
        while ( p.next != null ) {
            if ( p.data.getId() == riderId ) {
                p.next = p.next.next ;
                size -- ;
                return true ;
            }
            p = p.next ;
        }
        return false ;
    }
    
    public boolean removeByEmail(String email) {
        if ( head == null ) 
            return false ;
        if ( head.data.getEmail().equalsIgnoreCase(email) ) {
            head = head.next ;
            size -- ;
            return true ;
        }
        Node <IRider> p = head ;
        while ( p.next != null ) {
            if ( p.data.getEmail().equalsIgnoreCase(email) ) {
                p.next = p.next.next ;
                size -- ;
                return true ;
            }
            p = p.next ;
        }
        return false ;
    }
    
    
    public int removeByName(String fullName) {
      int NumOfRiders = 0 ;
        
        while ( head != null && head.data.getName().equals(fullName)) {
            head = head.next ;
            NumOfRiders ++ ;
        }
        // is else needed????
        Node <IRider> p = head ;
        while ( p != null && p.next != null ) {
            if ( p.next.data.getName().equals(fullName)) {
                p.next = p.next.next ;
                NumOfRiders ++ ;
            }
            //else
                p = p.next ;
        }
        size -= NumOfRiders ;
        return NumOfRiders ;
    } 
    
    
    public int removeByHomeCity(String homeCity) {
        int NumOfRiders = 0 ;
        
        while ( head != null && head.data.getHomeCity().equalsIgnoreCase(homeCity)) {
            head = head.next ;
            NumOfRiders ++ ;
        }
        // is else needed????
        Node <IRider> p = head ;
        while ( p != null && p.next != null ) {
            if ( p.next.data.getHomeCity().equalsIgnoreCase(homeCity)) {
                p.next = p.next.next ;
                NumOfRiders ++ ;
            }
            //else
                p = p.next ;
        }
        size -= NumOfRiders ;
        return NumOfRiders ;
    }

    public int size() {
        return size ;
    }

}
