public class Zombie extends Character {
    private Object weapon;
    
    public Zombie(String name, int healt, int power) {
        super(name, healt, power);
    }

    public String getRole() {
        return "Default";
    }
}