
package com.mycompany.project1;

public class RiderList implements IRiderList {
    
    private LinkedList <IRider> RiderList ;
    
    public RiderList () {
        RiderList = new LinkedList <IRider> () ;
    }

    public boolean add ( IRider rider ) {
        
        if ( rider == null )
            return false ;
        
        if ( RiderList.empty () ) {
            RiderList.insert(rider) ;
            return true ;
        }

        RiderList.findFirst () ;
        while ( true ) {
            
            IRider current = RiderList.retrieve() ;
            // Duplicate ID
            if ( current.getId() == rider.getId() )
               return false ;
            
            if ( current.getId() > rider.getId() ) {
                RiderList.update(rider);
                RiderList.insert ( current ) ;
                return true ;
            }
            
            if ( RiderList.last() )
                break ;
            RiderList.findNext () ;
        }
        
        RiderList.insert( rider ) ;
        return true ;
    }
    
     public IRider findById( int riderId ) {
         
         if ( RiderList.empty() )
             return null ;
         
         else {
             RiderList.findFirst() ;
             while ( true ) {
             if ( RiderList.retrieve().getId() == riderId )
                 return RiderList.retrieve() ;
             
             if ( RiderList.last () )
                 break ;
             
             RiderList.findNext(); 
             }    
         }
         return null ;
    }
     
     
    public LinkedList <IRider> findByName (String fullName) {
        LinkedList <IRider> Riders = new LinkedList <IRider> () ;
        
        if ( RiderList.empty() )
            return Riders ;
        
        else {
            RiderList.findFirst() ;
            while ( true ) {
                if ( RiderList.retrieve().getName().equals(fullName))
                    Riders.insert ( RiderList.retrieve() ) ;
                
                if ( RiderList.last () )
                 break ;
             
             RiderList.findNext(); 
             } 
            }
        return Riders ;
    }
    
    public IRider findByEmail(String email) {
                
        if ( RiderList.empty() )
            return null ;
        
        else {
            RiderList.findFirst() ;
            while ( true ) {
                if ( RiderList.retrieve().getEmail().equalsIgnoreCase(email))
                    return RiderList.retrieve() ;
                
                if ( RiderList.last () )
                 break ;
             
             RiderList.findNext(); 
             } 
            return null ;
         }
    }
    
    public LinkedList<IRider> findByHomeCity(String homeCity) {
        
        LinkedList <IRider> Riders = new LinkedList <IRider> () ;
        
        if ( RiderList.empty() )
            return Riders ;
        
        else {
            RiderList.findFirst() ;
            while ( true ) {
                if ( RiderList.retrieve().getHomeCity().equalsIgnoreCase(homeCity))
                    Riders.insert( RiderList.retrieve() ) ;
                
                if ( RiderList.last () )
                 break ;
             
             RiderList.findNext(); 
             } 
         }
        return Riders ;
    }
    
    
    public LinkedList <IRider> getAll () {
        
        LinkedList <IRider> Riders = new LinkedList <IRider> () ;
        
        if ( RiderList.empty() )
            return Riders ;
        
        else {
            RiderList.findFirst() ;
            while ( true ) {
                Riders.insert( RiderList.retrieve() ) ;
                if ( RiderList.last () )
                 break ;
             
             RiderList.findNext(); 
             } 
         }
        return Riders ;
    }


    public boolean removeById(int riderId) {
        
        if ( RiderList.empty() )
            return false ;
        
        else {
            RiderList.findFirst () ;
            while ( true ) {
                if ( RiderList.retrieve().getId() == riderId ) {
                    RiderList.remove() ;
                    return true ;
                }
                if ( RiderList.last () )
                    break ;
                
                RiderList.findNext () ;
            }
        }
        return false ;
    }
  
    
    public boolean removeByEmail(String email) {
        
        if ( RiderList.empty() )
            return false ;
        
        else {
            RiderList.findFirst () ;
            while ( true ) {
                if ( RiderList.retrieve().getEmail().equalsIgnoreCase(email)) {
                    RiderList.remove() ;
                    return true ;
                }
                if ( RiderList.last () )
                    break ;
                
                RiderList.findNext () ;
            }
        }
        return false ;
    }
    
    
    public int removeByName(String fullName) {
      int NumOfRiders = 0 ;
      
      if ( RiderList.empty() )
          return NumOfRiders ;
      
      else {
          RiderList.findFirst() ;
          while ( ! RiderList.last() ) {
              if ( RiderList.retrieve().getName().equals(fullName)) {
                  RiderList.remove() ;
                  NumOfRiders++ ;  
              }
              else
                  RiderList.findNext() ;
          }
          
          if ( RiderList.retrieve().getName().equals(fullName)) {
            RiderList.remove() ;    
            NumOfRiders++ ;  
          }
      }
        
        return NumOfRiders ;
    } 
    
    
    public int removeByHomeCity(String homeCity) {
        int NumOfRiders = 0 ;
      
        if ( RiderList.empty() )
          return NumOfRiders ;
      
      else {
          RiderList.findFirst() ;
          while ( ! RiderList.last() ) {
              if ( RiderList.retrieve().getHomeCity().equalsIgnoreCase(homeCity)) {
                  RiderList.remove() ;
                  NumOfRiders++ ;  
              }
              else
                  RiderList.findNext() ;
          }
          
          if ( RiderList.retrieve().getHomeCity().equalsIgnoreCase(homeCity)) {
            RiderList.remove() ;    
            NumOfRiders++ ;  
          }
      }
        
        return NumOfRiders ;
    } 


    public int size() {
        int size = 0 ;
        
        if ( RiderList.empty() )
            return size ;
        
        else {
           RiderList.findFirst () ;
           while ( true ) {
               size ++ ;
               if ( RiderList.last() )
                   break ;
               RiderList.findNext() ;
           }
        }  
    return size ; }

}
