package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember{
    protected int age;
	protected int yearsInService;
	protected String name;

    public myAbstractCrewMember(int age, int yearsInService, String name){
		this.age = age;
		this.yearsInService = yearsInService;
		this.name = name;
    }

	@Override
	public String getName() {
		return this.name;
	}

	@Override
    public int getAge() {
        return this.age;
	}

	@Override
	public int getYearsInService() {
		return this.yearsInService;
	}

	@Override
	public boolean equals(Object obj) {
		if (obj instanceof myAbstractCrewMember) {
			myAbstractCrewMember other = (myAbstractCrewMember) obj;
			return this.name.equals(other.name);
		}
		return false;
	}

	@Override
	public int hashCode() {
		return Objects.hash(this.name);
	}
}