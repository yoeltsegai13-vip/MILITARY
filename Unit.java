 class Unit {
    public void deploy() {
        System.out.println("Base unit deploying");
    }

     public Unit() {
        System.out.println("New Unit Constructor");
     }
     public void displayDetails() {
        System.out.println("Displaying default unit details");
    }
    public void displayDetails(String message) {
        System.out.println("Displaying details with message: " + message);
    }
}
