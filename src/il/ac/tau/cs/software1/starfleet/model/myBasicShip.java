package il.ac.tau.cs.software1.starfleet.model;
import java.util.Set;


public abstract class myBasicShip implements Spaceship {
    private final String name;
    private final int commissionYear;
    private final float maximalSpeed;
    private final Set<? extends  CrewMember> crew;
    private static final int BASE_FIRE_POWER = 10;

    public myBasicShip(String name, int commissionYear, float maximalSpeed, Set<? extends CrewMember> crew) {
        this.name = name;
        this.commissionYear = commissionYear;
        this.maximalSpeed = maximalSpeed;
        this.crew = crew;
    }
    @Override
    public String getName(){
        return name;
    }
    @Override
    public int getCommissionYear(){
        return commissionYear;
    }
    @Override
    public float getMaximalSpeed(){
        return maximalSpeed;
    }
    @Override
    public Set<? extends CrewMember> getCrewMembers(){
        return crew;
    }    
    @Override
    public int getFirePower(){
        return BASE_FIRE_POWER;
    }
     @Override
    public boolean equals(Object otherShip){
        if (otherShip instanceof myBasicShip) {
            return name.equals(((myBasicShip) otherShip).getName());
        }
        return false;

    }
    @Override
    public final int hashCode(){
        return name.hashCode();
    }
    @Override
    public String toString(){
        String res = getClass().getSimpleName() +"\n\tName=" + name +"\n\tCommissionYear=" + commissionYear + "\n\tMaximalSpeed=" + maximalSpeed +"\n\tFirePower=" + getFirePower() + "\n\tCrewMembers=" + crew.size()+ "\n\tAnnualMaintenanceCost=" + this.getAnnualMaintenanceCost();
        return res;
    }
}
