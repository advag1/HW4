package il.ac.tau.cs.software1.starfleet.model;

import java.util.List;
import java.util.Set;

public abstract class myAbstractBattleship extends myAbstractSpaceship {

    protected List<Weapon> weapons;

    public myAbstractBattleship(String name, int commissionYear, float maximalSpeed,
                                Set<? extends CrewMember> crewMembers, List<Weapon> weapons) {
        super(name, commissionYear, maximalSpeed, crewMembers);
        this.weapons = weapons;
    }

    public List<Weapon> getWeapon() {
        return this.weapons;
    }

    @Override
    public int getFirePower() {
        int totalFirePower = super.getFirePower();
        for (Weapon w : this.weapons) {
            totalFirePower += w.getFirePower();
        }
        return totalFirePower;
    }

    protected int getWeaponsCost() {
        int totalCost = 0;
        for (Weapon w : this.weapons) {
            totalCost += w.getAnnualMaintenanceCost();
        }
        return totalCost;
    }
    
    @Override
	public String toString() {
		return super.toString() + "\n"
				+ "\tWeaponArray=" + this.getWeapon();
	}
}