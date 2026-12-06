public abstract class Character {
    private final String name;
    private int health;
    private int power;
    private static final int MAX_HEALTH = 20;
    private static final int MAX_POWER = 15;

    public Character(String name, int health, int power) {
        this.name = name;
        setHealth(health);
        setPower(power);
    }

    public Character(String name, int health) {
        this(name, health, 1);
    }

    public Character(String name) {
        this(name, MAX_HEALTH);
    }

    public Character() {
        this("Unknown");
    }

    public String getName() {
        return name;
    }

    public int getHealth() {
        return health;
    }

    public void setHealth(int health) {
        this.health = Math.max(Math.min(health, MAX_HEALTH), 0);
    }

    public int getPower() {
        return power;
    }

    public void setPower(int power) {
        this.power = Math.max(Math.min(power, MAX_POWER), 0);
    }

    public String getRole() {
        return "Deafult";
    }

    public boolean isDied() {
        return getHealth() == 0;
    }

    public void giveDamage(Character c) {
        if (!c.isDied()) {
            c.takeDamage(this, c.getPower());
        }
    }

    public void takeDamage(Character c, int power) {
        setHealth(getHealth() - power);
    }

    @Override
    public String toString() {
        return String.format(
            "Character:%nName: %s%nHealth: %d%nPower: %d%nRole: %s%nisDied: %b",
            getName(),
            getHealth(),
            getPower(),
            getRole(),
            isDied()
        );
    }
}