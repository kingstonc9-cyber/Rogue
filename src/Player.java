import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Player {
    private static ArrayList<Creature> myCreatures = new ArrayList<>();
    static int MaxCreaturesOnTeam = 6;
    static int CreaturesOnTeam = myCreatures.size();

    public void setupStarter() {
        if (CreaturesOnTeam == 0) {
            new Game.StarterPick();
            CreaturesOnTeam = CreaturesOnTeam + 1;
        }
    }

    public static void PlayerChoice(){




    }


    public static void Catch(Creature OpposingCreature) {
        if (CreaturesOnTeam <= MaxCreaturesOnTeam) {
            addCreature(OpposingCreature);
        }
    }

    public static void addCreature(Creature a) {
        myCreatures.add(a);
    }
    public void printTeam() {

        // This says: "For every Creature (named 'c') inside 'myCreatures'..."
        for (Creature c : myCreatures) {
            System.out.println("- " + c.getName());
        }
    }

}








