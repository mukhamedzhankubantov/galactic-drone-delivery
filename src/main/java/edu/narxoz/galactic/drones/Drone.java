package edu.narxoz.galactic.drones;

public abstract class Drone {
    private final String id;
    private DroneStatus status;
    private final double maxPayloadKg;

    protected Drone(String id, double maxPayLoadKg) {
        if (maxPayLoadKg<=0){
            throw new IllegalArgumentException("maxPayLoadKg must be >0");
        }
        this.id = id;
        this.maxPayloadKg = maxPayLoadKg;
        this.status=DroneStatus.IDLE;
    }

    public String getId(){
        return this.id;
    }

    public DroneStatus getStatus(){
        return this.status;
    }

    public double getMaxPayloadKg(){
        return this.maxPayloadKg;
    }

    public abstract double speedKmPerMin();

    public void setStatus(DroneStatus status){
        this.status=status;
    }


}
