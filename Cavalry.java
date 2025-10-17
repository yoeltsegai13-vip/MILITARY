class Cavalry extends Unit {
    private int horseCount;

    public Cavalry(int horseCount) {
        this.horseCount = horseCount;
    }

    @Override
    public void deploy() {
        System.out.println("Cavalry unit deploying with " + horseCount + " horses");
    }

    public void charge() {
        System.out.println("Cavalry unit charging with " + horseCount + " horses");
    }
}
