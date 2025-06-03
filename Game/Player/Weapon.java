package Game.Player;

public class Weapon {
    private String name;
    private int damage;
    private double bonusDamage;

    public void Weapon_setName(String name){
        this.name = name;
    }

    public void Weapon_setDamage(int damage){
        this.damage = damage;
    }

    public void Weapon_setBonusDamage(double amount){
        bonusDamage = amount;
    }

    // =====================================================

    public String Weapon_getName(){
        return name;
    }

    public int Weapon_getDamage(){
        return damage;
    }

    public double Weapon_getBonusDamage(){
        return bonusDamage;
    }
}