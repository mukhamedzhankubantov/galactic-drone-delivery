package edu.narxoz.galactic.task;

import edu.narxoz.galactic.bodies.CelestialBody;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.drones.Drone;

public class DeliveryTask {
    private final CelestialBody origin;
    private final CelestialBody destination;
    private final Cargo cargo;
    private TaskState state;
    private Drone assignedDrone;

    public DeliveryTask(CelestialBody origin, CelestialBody destination, Cargo cargo){
        this.origin = origin;
        this.destination = destination;
        this.cargo = cargo;
        this.state =TaskState.CREATED;
        this.assignedDrone = null;
    }

    public CelestialBody getOrigin(){
        return this.origin;
    }
    public CelestialBody getDestination(){
        return this.destination;
    }
    public Cargo getCargo(){
        return this.cargo;
    }
    public TaskState getState(){
        return this.state;
    }
    public Drone getAssignedDrone(){
        return this.assignedDrone;
    }

    public double estimateTime(){
        if (assignedDrone == null){
            throw new IllegalStateException("assignedDrone is null");
        }
        double speed = assignedDrone.speedKmPerMin();
        if (speed<=0){
            throw new IllegalStateException("assignedDrone speed must be >0");

        }
        return origin.distanceTo(destination)/speed;
    }

    public void setState(TaskState state){
        this.state=state;
    }
    public void setAssignedDrone(Drone drone){
        this.assignedDrone = drone;
    }
}
