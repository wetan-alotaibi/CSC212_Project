package com.mycompany.project1;

public class SharedRide extends Ride implements ISharedRide {
    private LinkedList<IRider> participants;

    public SharedRide(String pickupLocation, IDateTime pickupTime, IDateTime dropoffTime,
                      String dropoffLocation, IDriver driver) {
        super(pickupLocation, pickupTime, dropoffTime, dropoffLocation, driver);
        participants = new LinkedList<IRider>();
    }

    public LinkedList<IRider> getParticipants() {
        return participants;
    }

 
 
      public boolean addParticipant(IRider rider) {
        // rule: the rider is already on this ride
        if (hasRider(rider.getId()))
            return false;
        // rule: an empty list: insert makes the first node
        if (participants.empty()) {
            participants.insert(rider);
            return true;
        }
        participants.findFirst();                 // move current to the last rider
        while (!participants.last())
            participants.findNext();
        participants.insert(rider);               // insert goes after current = at the end
        return true;
    }

    public boolean removeParticipantById(int riderId) {
        if (participants.empty())
            return false;
        participants.findFirst();
        while (!participants.last()) {
            if (participants.retrieve().getId() == riderId) {
                participants.remove();
                return true;
            }
            participants.findNext();
        }
        if (participants.retrieve().getId() == riderId) {   // the last rider
            participants.remove();
            return true;
        }
        return false;
    }

    public boolean isEmpty() {
        return participants.empty();
    }

    public boolean hasRider(int riderId) {
        if (participants.empty())
            return false;
        participants.findFirst();
        while (!participants.last()) {
            if (participants.retrieve().getId() == riderId)
                return true;
            participants.findNext();
        }
        return participants.retrieve().getId() == riderId;  // the last rider
    }

    public String toString() {
        String s = "Shared  " + super.toString() + " | Riders: ";
        if (participants.empty())
            return s + "none";
        participants.findFirst();
        while (!participants.last()) {
            IRider r = participants.retrieve();
            s = s + r.getId() + " " + r.getName() + ", ";
            participants.findNext();
        }
        IRider r = participants.retrieve();                 // the last rider
        return s + r.getId() + " " + r.getName();
    }
}
