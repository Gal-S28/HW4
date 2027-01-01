package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;
import java.util.Set;

public abstract class myAbstractSpaceship implements Spaceship {
    private String name;
    private int commissionYear;
    private float maximalSpeed;
    private Set<? extends CrewMember> crewMembers;
    public static final int FIRE_POWER = 10;

    protected myAbstractSpaceship(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crewMembers) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crewMembers = crewMembers;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getCommissionYear() {
        return commissionYear;
    }

    @Override
    public float getMaximalSpeed() {
        return maximalSpeed;
    }

    @Override
    public int getFirePower() {
        return FIRE_POWER;
    }

    @Override
    public Set<? extends CrewMember> getCrewMembers() {
        return crewMembers;
    }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof myAbstractSpaceship)) return false;
        myAbstractSpaceship otherSpaceship = (myAbstractSpaceship) other;
        return (this.getName().equals(otherSpaceship.getName()));
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    
    @Override
    public String toString() {
        return getClass().getSimpleName()
                + "\n\tName=" + getName()
                + "\n\tCommissionYear=" + getCommissionYear()
                + "\n\tMaximalSpeed=" + getMaximalSpeed()
                + "\n\tFirePower=" + getFirePower()
                + "\n\tCrewMembers=" + getCrewMembers().size()
                + "\n\tAnnualMaintenanceCost=" + getAnnualMaintenanceCost();
    }

}
