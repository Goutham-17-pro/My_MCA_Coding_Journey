class OverLodingDemo {

    void trail(int par, boolean par1) {
        System.out.println("No parameters");
    }

    void trail(int a) {
        System.out.println("One parameter: " + a);
    }

    void trail(int a, int b) {
        System.out.println("Two parameters: " + a + " and " + b);
    }

    int trail(int a, ) {
        System.out.println("One integer parameter: " + a);
        return a * a;
    }

    double trail(double a) {
        System.out.println("One double parameter: " + a);
        return a * a;
    }
}