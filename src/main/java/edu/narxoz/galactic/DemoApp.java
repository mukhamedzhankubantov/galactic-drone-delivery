package edu.narxoz.galactic;

import edu.narxoz.galactic.bodies.Planet;
import edu.narxoz.galactic.bodies.SpaceStation;
import edu.narxoz.galactic.cargo.Cargo;
import edu.narxoz.galactic.dispatcher.Dispatcher;
import edu.narxoz.galactic.dispatcher.Result;
import edu.narxoz.galactic.drones.HeavyDrone;
import edu.narxoz.galactic.drones.LightDrone;
import edu.narxoz.galactic.task.DeliveryTask;

public class DemoApp {
    public static void main(String[] args) {
        Planet earth = new Planet("Earth", 0,0, "Nitrogen-Oxygen");
        SpaceStation alpha = new SpaceStation("AlphaStation", 100, 0,3);

        Cargo heavyCargo = new Cargo(50, "Overweight crete");
        DeliveryTask task = new DeliveryTask(earth, alpha, heavyCargo);

        LightDrone light = new LightDrone("LD-1", 10);
        HeavyDrone heavy = new HeavyDrone("HD-1", 100);

        Dispatcher dispatcher = new Dispatcher();

        Result r1 = dispatcher.assignTask(task, light);
        System.out.println("1) Assign to HeavyDrone: ok="+ r1.ok() + ", reason="+ r1.reason());

        DeliveryTask task2 = new DeliveryTask(earth, alpha, heavyCargo);

        Result r2 = dispatcher.assignTask(task2, heavy);
        System.out.println("2) Assign to HeavyDrone: ok="+ r2.ok()+ ", reason="+ r2.reason());

        double time = task2.estimateTime();
        System.out.println("3) Estimated time (min): "+ time);

        Result r3 = dispatcher.completeTask(task2);
        System.out.println("4) Complete: ok="+ r3.ok() + ", reason="+ r3.reason());
        System.out.println("Final drone status: "+ heavy.getStatus());
        System.out.println("final task state: "+ task2.getState());

    }
}
