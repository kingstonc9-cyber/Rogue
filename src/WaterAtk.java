public class WaterAtk extends BaseAtk {

    public WaterAtk(Creature PlayerCreature, Creature OpposingCreature) {

        MyRandom.randomInt(3, 5);
        int minAttackDamage = 5;
        int maxAttackDamage = 10;
        this.attackDamage = (int)((PlayerCreature.AtkStat) * (MyRandom.randomInt(minAttackDamage, maxAttackDamage + 1)));

        doDamage(PlayerCreature, OpposingCreature);
    }

    public float doDamage(Creature currentCreature, Creature CreatureToDamage){
        CreatureToDamage.removePoints((int) attackDamage);
        System.out.println(currentCreature.getName() + " did " + attackDamage + " damage to " + CreatureToDamage.getName() + ".");
        System.out.println(CreatureToDamage.getName() + " now has " + CreatureToDamage.getNumPoints() + " points.\n");

        return 0;
    }
}
