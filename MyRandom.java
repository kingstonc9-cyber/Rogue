
public class FireCreature extends Creature {

    private float MaxHealth;
    private float Attack;
    private float Defence;

    // FireCreature settings (Stats)
    float minAtk = 1f;
    float maxAtk = 1.4f;
    float AtkStat = MyRandom.randomFloat(minAtk, maxAtk);

    public FireCreature(String name) {
        super(name);
    }


    public void FireCreature(int level) {
        Defence = ((20 + level) * DefStat );
        Attack = ((25 + level) * AtkStat );
        MaxHealth = ((20 + level) * HPStat );
    }


}