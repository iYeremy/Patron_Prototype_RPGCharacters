

public class Character implements Prototype {
    private String name;
    private String type;
    private int level;
    private int hp;
    private int energy;

    public Character(String name, String type, int level, int hp, int energy) {
        this.name = name;
        this.type = type;
        this.level = level;
        this.hp = hp;
        this.energy = energy;
    }

    // Constructor copia 
    public Character(Character p) {
        this.name = p.name;
        this.type = p.type;
        this.level = p.level;
        this.hp = p.hp;
        this.energy = p.energy;
    }

    @Override
    public Character clone() {
        return new Character(this); // deep copy
    }

    // setters para modificar clones
    public void setName(String name) { 
		this.name = name; 
	}
    
	public void setLevel(int level) { 
		this.level = level; 
	}

    public String toString() {
        return name + " (" + type + ") Nivel:" + level;
    }
}
