
package com.mycompany.project1;

public class DriverList implements IDriverList {
    
    private Node <IDriver> head ;
    private int size ;
    
    public DriverList () {
        head = null ;
        size = 0 ;
    }
    
    public boolean add( IDriver driver ) {
            Node <IDriver> temp = new Node <IDriver> () ;
            
            // if list is empty or 
            if ( head == null || driver.compareTo (head.data) < 0 ) {
                temp.next = head ;
                head = temp ;
                size++ ;
                return true ;
            }
            
            
                Node <IDriver> p = head ;
                while ( p.next != null && p.next.data.compareTo(driver) < 0 )
                    p = p.next ;
                if ( p.data.compareTo(driver) == 0 || (p.next != null && p.next.data.compareTo (driver) == 0 ))
                    return false ;
                
                temp.next = p.next ;
                p.next = temp ;
            
            size ++ ;
            return true ;
        }
    
    public IDriver findById(int driverId) {
        Node <IDriver> p = head ;
        while ( p != null ) {
            if ( p.data.getId() == driverId )
                return p.data ;
            p = p.next ;
        }
        return null ;
    }
    
    public LinkedList<IDriver> findByName(String fullName) {
        LinkedList <IDriver> result = new LinkedList <IDriver> () ;
        Node <IDriver> p = head ; 
        while ( p!= null ) {
            if ( p.data.getName().equals(fullName) )
                result.insert(p.data) ;
            p = p.next ;
        }
        return result ;
    }
    
    public IDriver findByVehiclePlate (String vehiclePlate) {
        Node <IDriver> p = head ; 
        while ( p != null ) {
            if ( p.data.getVehiclePlate().equals(vehiclePlate) )
                return p.data ;
            p = p.next ;
        }
        return null ; 
    }
    
    public LinkedList<IDriver> findByVehicleType (VehicleType vehicleType) {
        LinkedList <IDriver> result = new LinkedList <IDriver> () ;        
        Node <IDriver> p = head ; 
        while ( p != null ) {
            if ( p.data.getVehicleType().equals(vehicleType) )
                result.insert(  p.data );
            p = p.next ;
        }
        return result ; 
    }
 
    public LinkedList <IDriver> getAll () { 
            
        LinkedList <IDriver> result = new LinkedList <IDriver> () ;
        Node <IDriver> p = head ;
        while ( p != null ) {
            result.insert ( p.data ) ;
            p = p.next ;
        }
        
        return result ;
        
    }
    
    public boolean removeById ( int driverId ) {
        if ( head == null )
            return false ;
        if ( head.data.getId() == driverId ) {
            head = head.next ;
            size -- ;
            return true ;
        }
        
        Node <IDriver> p = head ;
        while ( p != null ) {
            if ( p.next.data.getId() == driverId ) {
                p.next = p.next.next ;
                size -- ;
                return true ;
            }
            p = p.next ;
        }
        return false ;    
    }

    public boolean removeByVehiclePlate(String vehiclePlate) {
        if ( head == null )
            return false ;
        if ( head.data.getVehiclePlate().equals(vehiclePlate) ) {
            head = head.next ;
            size -- ;
            return true ;
        }
        
        Node <IDriver> p = head ;
        while ( p != null ) {
            if ( head.data.getVehiclePlate().equals(vehiclePlate)  ) {
                p.next = p.next.next ;
                size -- ;
                return true ;
            }
            p = p.next ;
        }
        return false ;    
    }
    
    public int removeByName(String fullName) {
        int NumOfDrivers = 0 ;
        if ( head != null && head.data.getName().equals(fullName) ) {
            head = head.next ;
            NumOfDrivers ++ ;
        }
        
        Node <IDriver> p = head ;
        while ( p!= null && p.next != null ) {
            if ( p.next.data.getName().equals(fullName) ) {
                p.next = p.next.next ;
                NumOfDrivers ++ ;
            }
            p = p.next ;
        }
        
        size -= NumOfDrivers ;
        return NumOfDrivers ;
    }
    
    public int removeByVehicleType(VehicleType vehicleType) {
        int NumOfDrivers = 0 ;
        if ( head != null && head.data.getVehicleType().equals(vehicleType) ) {
            head = head.next ;
            NumOfDrivers ++ ;
        }
        
        Node <IDriver> p = head ;
        while ( p!= null && p.next != null ) {
            if ( p.next.data.getVehicleType().equals(vehicleType) ) {
                p.next = p.next.next ;
                NumOfDrivers ++ ;
            }
            p = p.next ;
        }
        
        size -= NumOfDrivers ;
        return NumOfDrivers ;
    }  
   

    public int size () {
        return size ;
    }
}
  
