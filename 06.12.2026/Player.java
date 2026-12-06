public class Player extends Character {
    private Weapon currentItem;
    
    public Player(String name, int healt, int power, Weapon currentItem) {
        super(name, healt, power);
        this.currentItem = currentItem;
    }

    @Override
    public void giveDamage(Character c) {
        if (!c.isDied()) {
            c.takeDamage(c, getPower() + currentItem.getPower());
        }
    }
}