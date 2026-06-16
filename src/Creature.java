public abstract class Creature {
    private float CurrentHealth;
    private float Attack;
    private float Defence;

    float minHealth = 0.5f;
    float maxHealth = 1f;
    float HPStat = MyRandom.randomFloat(minHealth, maxHealth);
    float minAtk = 0.5f;
    float maxAtk = 1f;
    float AtkStat = MyRandom.randomFloat(minAtk, maxAtk);
    float minDef = 0.5f;
    float maxDef = 1f;
    float DefStat = MyRandom.randomFloat(minDef, maxDef);


    public void Creature(int level) {
        Defence = ((20 + level) * DefStat );
        Attack = ((20 + level) * AtkStat );
        CurrentHealth = ((20 + level) * HPStat );
    }






    // This is the method you are trying to call
    public String getName() {
        String prompt = ("What would you like to name this creature?");
        String name = Input.getUserString(prompt);
        return name;
    }



    public void removePoints(int attackDamage) {
        CurrentHealth = CurrentHealth - attackDamage;
        if (CurrentHealth < 0) {
            CurrentHealth = 0;
        }
    }

    public float getNumPoints() {
        return CurrentHealth;
    }


/*
    public void removePoints(float pointsToRemove) {
        addPoints(-pointsToRemove);
    }

    public float getNumPoints() {
        return Health;
    }
*/

}




