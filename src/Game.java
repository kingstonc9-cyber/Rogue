import java.sql.SQLOutput;
import java.util.ArrayList;

public class Game {
    int Stage = 0;
    int AreaChange = 0;
    int AreaNumber = 0;

    public static class StarterPick {
        //pick a starter
        Creature starter = null;
        int player_choice = Input.getUserInt(1, 2, "Pick a starter");
        void Update() {
            if (player_choice == 1) {
                Creature starter = new FireCreature(5);
            }
            else {
                Creature starter = new WaterCreature(5);
            }
            /*
            else {
                Creature starter = new GrassCreature(5);
            }
*/

            Player.Catch(starter);

            System.out.println(starter + " has been added to your team!");
        }
    }


    public void run(int AreaChange) {
        while (Stage <= 100) {
            AreaChange = AreaChange + 20;
            if (Stage >= AreaChange){

            }


            AreaNumber = World.StageControl(AreaNumber);


        }
        System.out.println("Game Completed");
    }

}


