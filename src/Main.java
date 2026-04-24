public class Main {
    public static void main(String[] args) {

        PrototypeRegistry registry = new PrototypeRegistry();

        // crear prototipos base UNA sola vez
        registry.registerPrototype("warrior",
            new Character("BaseWarrior", "Warrior", 1, 100, 50));

        registry.registerPrototype("wizard",
            new Character("BaseMage", "Wizard", 1, 60, 120));

		registry.registerPrototype("archer", 
			new Character("BaseArcher", "Archer", 1, 40, 200));

        // clonar en lugar de crear desde cero
        Character p1 = registry.getPrototype("warrior");
        p1.setName("Thor");
        p1.setLevel(10);

        Character p2 = registry.getPrototype("wizard");
        p2.setName("Pepe");
        p2.setLevel(15);

		Character p3 = registry.getPrototype("archer");
        p3.setName("Isagi");
        p3.setLevel(15);

        System.out.println(p1);
        System.out.println(p2);
        System.out.println(p3);
    }
}
