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
}
