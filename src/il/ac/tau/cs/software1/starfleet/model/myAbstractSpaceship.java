package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    protected String name;
    protected int commissionYear;
    protected float maximalSpeed;
    protected Set<? extends CrewMember> crewMembers;

    public myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName() {
        return this.name;
    }

    @Override
    public int getCommissionYear() {
        return this.commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return this.maximalSpeed;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return this.crewMembers;
    }

    @Override
    public int getFirePower() {
        return 10;
    }

    @Override
	public boolean equals(Object obj) {
		if (obj instanceof myAbstractSpaceship) {
			myAbstractSpaceship other = (myAbstractSpaceship) obj;
			return this.name.equals(other.name);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.name);
	}

	@Override
	public String toString() {
		return this.getClass().getSimpleName() + "\n"
				+ "\tName=" + this.getName() + "\n"
				+ "\tCommissionYear=" + this.getCommissionYear() + "\n"
				+ "\tMaximalSpeed=" + this.getMaximalSpeed() + "\n"
				+ "\tFirePower=" + this.getFirePower() + "\n"
				+ "\tCrewMembers=" + this.getCrewMembers().size() + "\n"
				+ "\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
	}
}