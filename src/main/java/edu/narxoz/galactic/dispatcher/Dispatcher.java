package edu.narxoz.galactic.dispatcher;

import edu.narxoz.galactic.drones.Drone;
import edu.narxoz.galactic.drones.DroneStatus;
import edu.narxoz.galactic.task.DeliveryTask;
import edu.narxoz.galactic.task.TaskState;

public class Dispatcher {

    public Result assignTask(DeliveryTask task, Drone drone){
    if (task == null || drone == null){
        return Result.failure("task and drone must not be null");
    }
    if (drone.getStatus() != DroneStatus.IDLE){
        return  Result.failure("drone is not IDLE");
    }
    if (task.getState() != TaskState.CREATED){
        return Result.failure("task is not CREATED");
    }
    if (task.getCargo() == null){
        return  Result.failure("task cargo is null");
    }
    if (task.getCargo().getWeightKg() > drone.getMaxPayloadKg()){
        return  Result.failure("cargo overweight for this drone");
    }
    task.setAssignedDrone(drone);
    task.setState(TaskState.ASSIGNED);
    drone.setStatus(DroneStatus.IN_FLIGHT);

    return Result.success();
    }

    public Result completeTask(DeliveryTask task){
    if (task ==null){
        return  Result.failure("task must not be null");
    }
    if (task.getState() != TaskState.ASSIGNED){
        return Result.failure("task is not ASSIGNED");
    }
    if (task.getAssignedDrone() == null) {
            return Result.failure("assigned drone is null");
    }
    if (task.getAssignedDrone().getStatus() != DroneStatus.IN_FLIGHT) {
            return Result.failure("drone is not IN_FLIGHT");
    }

    task.setState(TaskState.DONE);
    task.getAssignedDrone().setStatus(DroneStatus.IDLE);
    return Result.success();
    }
}
