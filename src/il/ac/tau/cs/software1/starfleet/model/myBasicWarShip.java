package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myBasicWarShip extends myBasicShip {
    private final List<Weapon> weapons;

    public myBasicWarShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crew, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crew);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon(){
        return weapons;
    }

    @Override
    public int getFirePower(){
        int firePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            firePower += weapon.getFirePower();
        }
        return firePower;
    }

    protected int getWeaponsCost(){
        int cost = 0;
        for (Weapon weapon : weapons) {
            cost += weapon.getAnnualMaintenanceCost();
        }
        return cost;
    }

    @Override
    public String toString(){
        String res = super.toString() + "\n\tWeaponArray=" + weapons.toString();
        return res;
    }
}
