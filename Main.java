public class Main {

    public static void executeMission(Unit unit) {
        unit.deploy();
    }
    public static void main(String[] args) {

        Infantry infantry = new Infantry();
        Artillery artillery = new Artillery();

        Cavalry cavalry = new Cavalry(20);
        cavalry.deploy();
        cavalry.charge();
        executeMission(cavalry);
        infantry.deploy();
        artillery.deploy();


        infantry.displayDetails();
        infantry.displayDetails("Ready for operation");
        artillery.displayDetails();
        artillery.displayDetails("Target acquired");


        executeMission(infantry);
        executeMission(artillery);
    }
}
