package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {
    private List<Weapon> weapons;

    protected myAbstractBattleship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    @Override
    public int getFirePower() {
        int firePower = super.getFirePower();
        for (Weapon weapon : weapons) {
            firePower += weapon.getFirePower();
        }
        return firePower;
    }

    public List<Weapon> getWeapon() {
        return weapons;
    }

    public int getWeaponsCost() {
        int totalCost = 0;
        for (Weapon weapon : weapons) {
            totalCost += weapon.getAnnualMaintenanceCost();
        }
        return totalCost;
    }

    @Override
    public String toString() {
        return super.toString()
                + "\n\tWeaponArray=" + getWeapon();
    }
    
}
