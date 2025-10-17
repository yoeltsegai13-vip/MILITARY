class Artillery extends Unit {
    private int firepower;

    public Artillery(int firepower) {
        this.firepower = firepower;
    }

    @Override
    public void deploy() {
        System.out.println("Artillery unit deploying for fire support with " + firepower + " firepower");
    }

    public void bombard() {
        System.out.println("Artillery unit bombarding with " + firepower + " firepower");
    }
}
