public class Main {
    public static void executeMission(Unit unit) {
        unit.deploy();
        unit.displayDetails("Mission executing");
    }

    public static void main(String[] args) {
        Infantry infantry = new Infantry();
        Artillery artillery = new Artillery();
        Cavalry cavalry = new Cavalry(25, "Medium");

        System.out.println("Unit Deployments:");
        cavalry.deploy();
        cavalry.charge();
        infantry.deploy();
        artillery.deploy();

        System.out.println("\nUnit Details:");
        infantry.displayDetails();
        infantry.displayDetails("Ready");
        artillery.displayDetails();
        artillery.displayDetails("Target acquired");
        cavalry.displayCavalryDetails();

        System.out.println("\nExecuting Missions:");
        executeMission(infantry);
        executeMission(artillery);
        executeMission(cavalry);
    }
}
