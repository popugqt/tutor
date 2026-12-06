public enum Weapon {
    DiamondSword("Алмазный меч", 7), HealthStick("Лечебная палка", -2), Hands("Рукопашка", 0);
    
    private final String name;
    private int power;
    
    Weapon(String name, int power) {
        this.name = name;
        this.power = power;
    }

    public int getPower() {
        return power;
    }

    @Override
    public String toString() {
        return String.format(
            "Weapon(name=%s, power=%d)", name, power
        );
    }
}