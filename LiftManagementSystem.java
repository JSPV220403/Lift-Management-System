import java.util.*;

public class LiftManagementSystem {
    private List<Lift> lifts;

    public LiftManagementSystem() {
        lifts = new ArrayList<>();
        // Initialize lifts with their respective capacities and floor restrictions
        lifts.add(new Lift("L1", 0, 5, 4));   // L1: 4 people, floors 0-5
        lifts.add(new Lift("L2", 0, 5, 6));   // L2: 6 people, floors 0-5
        lifts.add(new Lift("L3", 6, 10, 8));  // L3: 8 people, floors 6-10
        lifts.add(new Lift("L4", 6, 10, 10)); // L4: 10 people, floors 6-10
        lifts.add(new Lift("L5", 0, 10, 12)); // L5: 12 people, floors 0-10
    }

    public void displayLiftPositions() {
        System.out.print("Lift   : ");
        for (Lift lift : lifts) {
            System.out.print(lift + " ");
        }
        System.out.println();
        
        System.out.print("Floor  : ");
        for (Lift lift : lifts) {
            System.out.print(lift.getCurrentFloor() + "  ");
        }
        System.out.println();
    }

    public void assignLift(int sourceFloor, int destinationFloor, int numPeople) {
        if (!isValidFloor(sourceFloor) || !isValidFloor(destinationFloor)) {
            System.out.println("Invalid floor number!");
            return;
        }

        Lift bestLift = findBestLift(sourceFloor, destinationFloor, numPeople);
        if (bestLift != null) {
            bestLift.setCurrentFloor(destinationFloor);
            System.out.println(bestLift.getName() + " is assigned");
            System.out.println("Reason: Nearest available lift, distance=" + 
                Math.abs(bestLift.getCurrentFloor() - sourceFloor) + 
                " floors, capacity=" + bestLift.getCapacity() + " people");
            displayLiftPositions();
        } else {
            System.out.println("No suitable lift available!");
            System.out.println("Reason: No lift meets the requirements for floor range and capacity");
        }
    }

    private Lift findBestLift(int sourceFloor, int destinationFloor, int numPeople) {
        Lift.Direction requestDirection = sourceFloor < destinationFloor ? Lift.Direction.UP : Lift.Direction.DOWN;
        Lift nearestLift = null;
        int minDistance = Integer.MAX_VALUE;
        int minStops = Integer.MAX_VALUE;

        for (Lift lift : lifts) {
            if (lift.isUnderMaintenance()) continue;
            if (numPeople > lift.getCapacity()) continue;
            if (!isLiftInValidRange(lift, sourceFloor, destinationFloor)) continue;

            int distance = Math.abs(lift.getCurrentFloor() - sourceFloor);
            int stops = lift.calculateStops(sourceFloor, destinationFloor);

            if (distance < minDistance) {
                minDistance = distance;
                minStops = stops;
                nearestLift = lift;
            } else if (distance == minDistance) {
                if (lift.getCurrentDirection() == requestDirection && 
                    nearestLift.getCurrentDirection() != requestDirection) {
                        // Prefer lift going in same direction
                    nearestLift = lift;
                } else if (stops < minStops) {
                     // If direction same/different, prefer fewer stops
                    minStops = stops;
                    nearestLift = lift;
                }
            }
        }

        if (nearestLift != null) {
            // Set the direction of the nearest lift to the request direction
            nearestLift.setCurrentDirection(requestDirection);
        }
        return nearestLift;
    }

    private boolean isLiftInValidRange(Lift lift, int sourceFloor, int destinationFloor) {
        return sourceFloor >= lift.getMinFloor() && sourceFloor <= lift.getMaxFloor() &&
               destinationFloor >= lift.getMinFloor() && destinationFloor <= lift.getMaxFloor();
    }

    private boolean isValidFloor(int floor) {
        return floor >= 0 && floor <= 10;
    }

    public void setLiftMaintenance(String liftName, boolean maintenance) {
        for (Lift lift : lifts) {
            if (lift.getName().equals(liftName)) {
                lift.setUnderMaintenance(maintenance);
                if (maintenance) {
                    System.out.println(liftName + " is now under maintenance");
                } else {
                    System.out.println(liftName + " is now operational");
                }
                return;
            }
        }
        System.out.println("Invalid lift name!");
    }
} 