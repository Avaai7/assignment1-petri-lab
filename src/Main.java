public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("First Colony", 20);
        Microbe invalid = new Microbe("", "E.coli", 500, -3);
        System.out.println("Invalid input -> " + invalid);

        dish.add(new Microbe("Adil", "E.coli", 99, 1.0));
        dish.add(new Microbe("Tiny", "E.coli", 85, 0.5));
        dish.add(new Microbe("Bob", "E.coli", 50, 2.0));
        dish.add(new Microbe("Ada", "B.subtilis", 60, 1.5));
        dish.add(new Microbe("Bea", "B.subtilis", 45, 1.0));
        dish.add(invalid);
        dish.add(new Microbe("Giant", "B.subtilis", 30, 10.0));

        for (int tick = 1; tick <= 8; tick++) {
            if (tick <= 2) dish.feedAll(20);
            dish.tick();
            dish.printReport();
            dish.removeDead();
        }
        System.out.println("Final: " + dish);
        System.out.println("Strongest: " + dish.strongest());
        System.out.printf("Average energy: %.1f%n", dish.averageEnergy());
    }
}
