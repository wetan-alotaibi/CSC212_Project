
package com.mycompany.project1;

public class RideList implements IRideList {
    
    private Node <IRide> head ;
    private int size ;
    
    public RideList () {
        head = null ;
        size = 0 ;
    }
    
    public boolean addRide(IRide ride) {
            Node <IRide> temp = new Node <IRide> () ;
            
            // if list is empty or 
            if ( head == null || ride.compareTo (head.data) < 0 ) {
                temp.next = head ;
                head = temp ;
            }
            
            else {
                Node <IRide> p = head ;
                while ( p!= null && p.next.data.compareTo(ride) <= 0 )
                    p = p.next ;
                temp.next = p.next ;
                p.next = temp ;
            }
            size ++ ;
            return true ;
        }
    
    public boolean removeRideById (int rideId) {
        if ( head == null )
            return false ;
        if ( head.data.getRideId() == rideId ) {
            head = head.next ;
            size -- ;
            return true ;
        }
        
        Node <IRide> p = head ;
        while ( p.next != null ) {
            if ( p.data.getRideId() == rideId ) {
                p.next = p.next.next ;
                size -- ;
                return true ;
            }
            p = p.next ;
        }
        return false ;      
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
        
    
    public LinkedList<IRide> findByPickupLocation(String pickupLocation) {
        LinkedList <IRide> result = new LinkedList <IRide> () ;
        
        Node <IRide> p = head ;
        while ( p != null ) {
            if ( p.data.getPickupLocation().equals(pickupLocation))
                result.insert(p.data);
            p = p.next ;
        }
        
        return result ;
    }
    
    public LinkedList<IRide> findByRiderName(String riderFullName) {
        LinkedList <IRide> result = new LinkedList <IRide> () ;
        
        Node <IRide> p = head ;
        while ( p != null ) {
            if ( hasRiderNamed ( p.data , riderFullName ) )
                result.insert ( p.data ) ;
            p = p.next ;
        }
        return result ;
    }
    
    private boolean hasRiderNamed ( IRide ride , String name ) {
        if ( ride instanceof IPrivateRide ) {
            IPrivateRide pr = ( IPrivateRide ) ride ;
            return pr.getRider().getName().equals(name) ;
        }
        
        ISharedRide sr = ( ISharedRide ) ride ;
        LinkedList <IRider> riders = SharedRide.getParticipants () ;
        if ( riders.empty() )
            return false ;
        riders.findFirst () ;
        while ( !riders.last()) {
            if ( riders.retrieve().getName().equals(name))
               return true ;
            riders.findNext () ;
        }
        return riders.retrieve().getName().equals(name) ;
    }
  

 
    

    
    public int size () {
        return size ;
    }
    
}
