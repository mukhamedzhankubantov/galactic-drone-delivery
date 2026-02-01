package edu.narxoz.galactic.drones;

public class HeavyDrone extends Drone{
    public HeavyDrone(String id, double maxPayLoadKg){
        super(id, maxPayLoadKg);
    }

    @Override
    public double speedKmPerMin(){
        return 5.0;
    }
}
