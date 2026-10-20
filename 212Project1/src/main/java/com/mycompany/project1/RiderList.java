
package com.mycompany.project1;

public class RiderList implements IRideList {
    
    private Node <IRider> head ;
    private int size ;
    
    public RiderList () {
        head = null ;
        size = 0 ;
    }

    @Override
    public boolean addRide(IRide ride) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public boolean removeRideById(int rideId) {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Object getAllAlphabetically() {
        throw new UnsupportedOperationException("Not supported yet."); 
    }

    @Override
    public Object findByPickupLocation(String pickupLocation) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Object findByRiderName(String riderFullName) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public int size() {
        return size ;
    }

    }
