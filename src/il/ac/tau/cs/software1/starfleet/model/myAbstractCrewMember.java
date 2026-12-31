package il.ac.tau.cs.software1.starfleet.model;

import java.util.Objects;

public abstract class myAbstractCrewMember implements CrewMember {
    private String name;
    private int age;
    private int yearsInService;

    protected myAbstractCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public int getAge() {
        return age;
    }

    @Override
    public int getYearsInService() {
        return yearsInService;
    }
    
    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof myAbstractCrewMember)) return false;
        myAbstractCrewMember otherCrewMember = (myAbstractCrewMember) other;
        return (this.getName().equals(otherCrewMember.getName()));
          
    }

    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
}
