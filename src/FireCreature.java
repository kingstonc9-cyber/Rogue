import java.util.ArrayList;
public class FireCreature extends Creature {

    private float MaxHealth;
    private float Attack;
    private float Defence;
    ArrayList<Integer> Stats = new ArrayList<>();
    // FireCreature settings (Stats)
    float minAtk = 1f;
    float maxAtk = 1.4f;
    float AtkStat = MyRandom.randomFloat(minAtk, maxAtk);

    public ArrayList<Integer> getFireStats(int level) {
        ArrayList<Integer> stats = new ArrayList<>();


        Defence = ((25 + level) * DefStat );
        Stats.add((int) Defence);
        Attack = ((20 + level) * AtkStat );
        Stats.add((int) Attack);
        MaxHealth = ((20 + level) * HPStat );
        Stats.add((int) MaxHealth);
        return Stats;

    }




}