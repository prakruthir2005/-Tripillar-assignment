package TripillarAssignment2;

class Static {
    static int count = 0;

    static void display() {
        System.out.println("Static method called");
    }

    public static void main(String[] args) {
        System.out.println(count);
        display();
    }
}
