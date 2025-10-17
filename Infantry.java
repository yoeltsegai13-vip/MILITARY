class Infantry extends Unit {
    private int troopCount;

    public Infantry(int troopCount) {
        this.troopCount = troopCount;
    }

    @Override
    public void deploy() {
        System.out.println("Infantry unit deploying for ground operation with " + troopCount + " troops");
    }

    public void engageEnemy() {
        System.out.println("Infantry unit engaging enemy with " + troopCount + " troops");
    }
}
