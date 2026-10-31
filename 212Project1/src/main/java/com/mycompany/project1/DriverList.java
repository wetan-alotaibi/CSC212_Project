
package com.mycompany.project1;

public class DriverList implements IDriverList {
    
    private LinkedList <IDriver> DriverList ;
    
    public DriverList () {
        DriverList = new LinkedList <IDriver> () ;    
    }
    
    public boolean add( IDriver driver ) {
        if ( driver == null )
            return false ;
        
        if ( DriverList.empty () ) {
            DriverList.insert(driver) ;
            return true ;
        }

        DriverList.findFirst () ;
        while ( true ) {
            
            IDriver current = DriverList.retrieve() ;
            // Duplicate ID
            if ( current.getId() == driver.getId() )
               return false ;
            
            if ( current.getId() > driver.getId() ) {
                DriverList.update( driver );
                DriverList.insert ( current ) ;
                return true ;
            }
            
            if ( DriverList.last() )
                break ;
            DriverList.findNext () ;
        }
        
        DriverList.insert( driver ) ;
        return true ;
    }
    
    
    public IDriver findById(int driverId) {
        
        if ( DriverList.empty() )
             return null ;
         
         else {
             DriverList.findFirst() ;
             while ( true ) {
             if ( DriverList.retrieve().getId() == driverId )
                 return DriverList.retrieve() ;
             
             if ( DriverList.last () )
                 break ;
             
             DriverList.findNext(); 
             }    
         }
         return null ;
    }
    
    
    public LinkedList<IDriver> findByName(String fullName) {
        LinkedList <IDriver> Drivers = new LinkedList <IDriver> () ;
        
        if ( fullName == null || DriverList.empty() )
            return Drivers ;
        
        else {
            DriverList.findFirst() ;
            while ( true ) {
                if ( DriverList.retrieve().getName().equals(fullName))
                    Drivers.insert ( DriverList.retrieve() ) ;
                
                if ( DriverList.last () )
                 break ;
             
             DriverList.findNext(); 
             } 
            }
        return Drivers ;
    }
    
    public IDriver findByVehiclePlate (String vehiclePlate) {
        
        if ( vehiclePlate == null || DriverList.empty() )
             return null ;
         
         else {
             DriverList.findFirst() ;
             while ( true ) {
             if ( DriverList.retrieve().getVehiclePlate().equals(vehiclePlate) )
                 return DriverList.retrieve() ;
             
             if ( DriverList.last () )
                 break ;
             
             DriverList.findNext(); 
             }    
         }
         return null ;
    }
    
    public LinkedList<IDriver> findByVehicleType (VehicleType vehicleType) {
        LinkedList <IDriver> Drivers = new LinkedList <IDriver> () ;        
                
        if ( vehicleType == null || DriverList.empty() )
            return Drivers ;
        
        else {
            DriverList.findFirst() ;
            while ( true ) {
                if ( DriverList.retrieve().getVehicleType().equals(vehicleType))
                    Drivers.insert ( DriverList.retrieve() ) ;
                
                if ( DriverList.last () )
                 break ;
             
             DriverList.findNext(); 
             } 
            }
        return Drivers ;
    }
 
    public LinkedList <IDriver> getAll () { 
            
        LinkedList <IDriver> Riders = new LinkedList <IDriver> () ;
        
        if ( DriverList.empty() )
            return Riders ;
        
        else {
            DriverList.findFirst() ;
            while ( true ) {
                Riders.insert( DriverList.retrieve() ) ;
                if ( DriverList.last () )
                 break ;
             
             DriverList.findNext(); 
             } 
         }
        return Riders ;
    }
    
    
    public boolean removeById ( int driverId ) {
        
        if ( DriverList.empty() )
            return false ;
        
        else {
            DriverList.findFirst () ;
            while ( ! DriverList.last () ) {
                if ( DriverList.retrieve().getId() == driverId ) {
                    DriverList.remove() ;
                    return true ;
                }
                else
                    DriverList.findNext () ;
            }
            
            if ( DriverList.retrieve().getId() == driverId ) {
                    DriverList.remove() ;
                    return true ; }
        }
        return false ;
    }


    public boolean removeByVehiclePlate(String vehiclePlate) {
        
        if ( DriverList.empty() )
            return false ;
        
        else {
            DriverList.findFirst () ;
            while ( ! DriverList.last () ) {
                if ( DriverList.retrieve().getVehiclePlate().equals(vehiclePlate)) {
                    DriverList.remove() ;
                    return true ;
                }
                else
                    DriverList.findNext () ;
            }
            
            if ( DriverList.retrieve().getVehiclePlate().equals(vehiclePlate)) {
                    DriverList.remove() ;
                    return true ; }
        }
        return false ;
    }
    
    
    public int removeByName(String fullName) {
        int Num = 0 ;
        
        if ( DriverList.empty() )
            return Num ;
        
        else {
            DriverList.findFirst () ;
            while ( ! DriverList.last () ) {
                if ( DriverList.retrieve().getName().equals(fullName)) {
                    DriverList.remove() ;
                    Num ++ ;
                }
                else
                    DriverList.findNext () ;
            }
            
            if ( DriverList.retrieve().getName().equals(fullName)) {
                    DriverList.remove() ;
                    Num ++ ; }
        }
        return Num ;
    }
    
    
    public int removeByVehicleType(VehicleType vehicleType) {
       int Num = 0 ;
        
        if ( DriverList.empty() )
            return Num ;
        
        else {
            DriverList.findFirst () ;
            while ( ! DriverList.last () ) {
                if ( DriverList.retrieve().getVehicleType().equals(vehicleType)) {
                    DriverList.remove() ;
                    Num ++ ;
                }
                else
                    DriverList.findNext () ;
            }
            
            if ( DriverList.retrieve().getVehicleType().equals(vehicleType)) {
                    DriverList.remove() ;
                    Num ++ ; }
        }
        return Num ;
    }
   

    public int size () {
        int size = 0 ;
        
        if ( DriverList.empty() )
            return size ;
        
        else {
           DriverList.findFirst () ;
           while ( true ) {
               size ++ ;
               if ( DriverList.last() )
                   break ;
               DriverList.findNext() ;
           }
        }  
    return size ; }
    }
  
