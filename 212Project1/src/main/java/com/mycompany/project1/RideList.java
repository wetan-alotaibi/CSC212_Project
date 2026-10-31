
package com.mycompany.project1;

public class RideList implements IRideList {
    
    private LinkedList <IRide> RideList ;

    
    public RideList () {
       RideList = new LinkedList <IRide> () ;
    }
    
    public boolean addRide(IRide ride) {
      if ( ride == null )
         return false ;

      if ( containsRideId ( ride.getRideId() ) )
         return false ;

      LinkedList <IRide> sorted = new LinkedList <IRide>();
      boolean inserted = false;

      if ( ! RideList.empty() ) {
         RideList.findFirst();

         while (true) {
            IRide current = RideList.retrieve();

            if (!inserted && ride.compareTo(current) < 0) {
               sorted.insert(ride);
               inserted = true;
            }

            sorted.insert(current);

            if (RideList.last())
               break;

            RideList.findNext();
         }
      }

      if (!inserted)
         sorted.insert(ride);

      RideList = sorted;
      return true;
   }

    
    
    public boolean removeRideById (int rideId) {
        
        if ( RideList.empty() )
             return false ;
         
         else {
             RideList.findFirst() ;
             while ( ! RideList.last() ) {
             if ( RideList.retrieve().getRideId() == rideId ) {
                RideList.remove ()  ;
                return true ;   
             }
            else
                RideList.findNext(); 
             }
        if ( RideList.retrieve().getRideId() == rideId ) {
            RideList.remove ()  ;
            return true ;   
             } 
             
         }
         return false ;
    }
    
    
        public LinkedList <IRide> getAllAlphabetically () {
        
        LinkedList <IRide> Rides = new LinkedList <IRide> () ;
        
        if ( RideList.empty () )
            return Rides ;
        else {
            RideList.findFirst() ;
            while ( true ) {
                Rides.insert ( RideList.retrieve() ) ;
                
                if ( RideList.last() )
                     break ;
            RideList.findNext () ;
  
            }
        }
        
        return Rides ;
    }
        
    
    public LinkedList<IRide> findByPickupLocation(String pickupLocation) {
        LinkedList <IRide> Rides = new LinkedList <IRide> () ;
        
        if ( RideList.empty() )
            return Rides ;
        
        else {
            RideList.findFirst();
            while ( true ) {
                if ( RideList.retrieve().getPickupLocation().equals(pickupLocation))
                    Rides.insert(RideList.retrieve());
                if ( RideList.last() )
                     break ;
            RideList.findNext () ;
                
            }
        }
        return Rides ;
    }
    
    public LinkedList<IRide> findByRiderName(String riderFullName) {
        LinkedList <IRide> Rides = new LinkedList <IRide> () ;

        if ( riderFullName == null || RideList.empty() )
           return Rides ;
        
        RideList.findFirst();

        while (true) {
         IRide ride = RideList.retrieve();
         boolean found = false;

        if (ride instanceof IPrivateRide) {
            IRider rider = ((IPrivateRide) ride).getRider();

            if (rider != null && rider.getName().equalsIgnoreCase(riderFullName))
               found = true;
         }
         
        else 
           if (ride instanceof ISharedRide) {
            LinkedList<IRider> participants = ((ISharedRide) ride).getParticipants();

            if (!participants.empty()) {
               participants.findFirst();

               while (true) {
                  IRider rider = participants.retrieve();

                  if (rider.getName().equals(riderFullName)) {
                     found = true;
                     break;
                  }

                  if (participants.last())
                      break;

                  participants.findNext();
               }
            }
         }

        if (found)
            Rides.insert(ride);

        if (RideList.last())
           break;

        RideList.findNext();
      }

      return Rides;
   }
   
   
    
    public int size() {
        int size = 0 ;
        
        if ( RideList.empty() )
            return size ;
        
        else {
           RideList.findFirst () ;
           while ( true ) {
               size ++ ;
               if ( RideList.last() )
                   break ;
               RideList.findNext() ;
           }
        }  
    return size ; }
    
    // Helper method
    private boolean containsRideId(int rideId) {
      if (RideList.empty())
         return false;

      RideList.findFirst();

      while (true) {
         if (RideList.retrieve().getRideId() == rideId)
            return true;

         if (RideList.last())
            break;

         RideList.findNext();
      }

      return false;
   }
    
}
