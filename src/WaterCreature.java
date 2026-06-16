import java.util.ArrayList;
public class WaterCreature extends Creature {

    private float MaxHealth;
    private float Attack;
    private float Defence;
    ArrayList<Integer> Stats = new ArrayList<>();
    // WaterCreature settings (Stats)
    float minDef = 1f;
    float maxDef = 1.4f;
    float DefStat = MyRandom.randomFloat(minDef, maxDef);



    public ArrayList<Integer> getWaterStats(int level) {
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