class Cavalry extends Unit {
    private int horseCount;
    private String cavalryType;

    public Cavalry(int horseCount, String cavalryType) {
        this.horseCount = horseCount;
        this.cavalryType = cavalryType;
    }

    @Override
    public void deploy() {
        System.out.println(cavalryType + " cavalry unit deploying with " + horseCount + " horses");
    }

    public void charge() {
        System.out.println(cavalryType + " cavalry unit charging with " + horseCount + " horses");
    }

    public void displayCavalryDetails() {
        System.out.println("Cavalry Type: " + cavalryType);
        System.out.println("Horse Count: " + horseCount);
    }
}