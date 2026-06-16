public interface DealsDamage {
    //public static float doDamage(Creature currentCreature, Creature CreatureToDamage);

    default void dealsDamage(float AttackDmg, Creature CreatureToDamage){
    }
}
