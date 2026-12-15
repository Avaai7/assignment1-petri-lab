public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) { passed++; System.out.println("PASS " + name); }
        else { failed++; System.out.println("FAIL " + name); }
    }

    public static void main(String[] args) {
        Microbe normal = new Microbe("A", "E.coli", 60, 1.5);
        check("normal constructor energy", normal.getEnergy() == 60);
        check("normal metabolism rounds up", normal.metabolism() == 5);
        check("normal eat increases energy", normal.eat(10) && normal.getEnergy() == 70);
        check("normal division creates daughter", new Microbe("B", "E", 90, 1).divide() != null);
        Microbe boundary = new Microbe("edge", "E", 0, 0.5);
        check("zero energy is valid", boundary.getEnergy() == 0 && boundary.isAlive());
        check("minimum size metabolism", boundary.metabolism() == 2);
        check("maximum constructor values valid", new Microbe("max", "E", 100, 10).getSize() == 10);
        Microbe invalid = new Microbe(" ", null, 101, Double.NaN);
        check("invalid constructor values replaced", invalid.getName().equals("microbe") && invalid.getSpecies().equals("unknown") && invalid.getEnergy() == 50 && invalid.getSize() == 1.0);
        check("blank name rejected", !normal.setName(" ") && normal.getName().equals("A"));
        check("NaN size rejected", !normal.setSize(Double.NaN));
        check("nonpositive food rejected", !normal.eat(0));
        PetriDish dish = new PetriDish("test", 2);
        check("dish rejects null and protects capacity", !dish.add(null) && dish.add(normal) && dish.add(boundary) && !dish.add(invalid));
        check("dish get bounds", dish.get(-1) == null && dish.get(0) == normal);
        check("tick removes starvation after removeDead", dish.tick() == 0 && dish.getTickNumber() == 1 && dish.removeDead() == 1);
        check("empty alive average", new PetriDish("empty", 0).averageEnergy() == 0.0);
        System.out.println("Passed: " + passed + " | Failed: " + failed);
        if (failed != 0) System.exit(1);
    }
}
