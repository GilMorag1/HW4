package il.ac.tau.cs.software1.starfleet.model;

public abstract class myBasicCrewMember implements CrewMember {
    private final String name;
    private final int age;
    private final int yearsInService;

    public myBasicCrewMember(String name, int age, int yearsInService) {
        this.name = name;
        this.age = age;
        this.yearsInService = yearsInService;
    }
    @Override
    public String getName(){
        return this.name;
    }
    @Override
    public int getAge(){
        return this.age;
    }
    @Override
    public int getYearsInService(){
        return this.yearsInService;
    }
    @Override
    public boolean equals(Object otherCrewMember){
        if (otherCrewMember instanceof myBasicCrewMember) {
            return name.equals(((myBasicCrewMember) otherCrewMember).getName());
        }
        return false;

    }
    @Override
    public final int hashCode(){
        return name.hashCode();
    }
}
