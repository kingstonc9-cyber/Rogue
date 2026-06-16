import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public class World {
    int Stage = 0;
    static int NewChange = 20;
    static int number;
    static int minInclusive = 2;
    static int maxExclusive = 3;
    private ArrayList<Integer> stats;

    public static int StageControl(int CurrentArea) {
        number = MyRandom.randomInt(minInclusive, maxExclusive);

        while (number == CurrentArea){
            number = MyRandom.randomInt(minInclusive, maxExclusive);
        }
        AreaChange(number);
        return (number);
    }
    public static void AreaChange(int number){
        String Area = "Fields";

        if (number == 0){
            Area = "Town";
            minInclusive = 1;
            maxExclusive = 3;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            if (number == 1 ){
                //Spawn Green
            }
            else if (number == 2){
                //Spawn Red
            }
            //Spawn Blue
        }
        /*
        else if (number == 1){
            Area = "Forest";
            minInclusive = 1;
            maxExclusive = 4;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            if (number == 1 || number == 2){
                //Spawn Green
            }
            else if (number == 3){
                //Spawn Red
            }
            //Spawn Blue
        }
        */

        else if (number == 2){
            Area = "River";
            minInclusive = 1;
            maxExclusive = 3;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            if (number == 1 || number == 2){
                //Spawn Blue
            }
            else if (number == 3){
                //Spawn Red
            }
            //Spawn Green
        }
        else if (number == 3){
            Area = "Savanna";
            minInclusive = 1;
            maxExclusive = 3;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            if (number == 1 || number == 2){
                //Spawn Red
            }
            else if (number == 3){
                //Spawn Blue
            }
            //Spawn Green
        }

        System.out.println("Entering new area: " + Area );

    }

    public static void GenNewCreature(int StageNumber, int AreaNumber){
        if (AreaNumber == 2){

            minInclusive = 1;
            maxExclusive = 3;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            if (number == 1 || number == 2){

                WaterCreature obj = new WaterCreature(); // replace with your class name
                ArrayList<Integer> stats = obj.getWaterStats(5);

            }
            else if (number == 3){

                FireCreature obj = new FireCreature(); // replace with your class name
                ArrayList<Integer> stats = obj.getFireStats(5);
            }
            //Spawn Green
        }

        else if (AreaNumber == 3) {

            minInclusive = 1;
            maxExclusive = 3;
            number = MyRandom.randomInt(minInclusive, maxExclusive);
            double v = StageNumber * 0.9;
            int x = ((int) v);
            if (number == 1 || number == 2) {

                FireCreature obj = new FireCreature(); // replace with your class name
                ArrayList<Integer> stats = obj.getFireStats(x);

            }
            else if (number == 3) {


                WaterCreature obj = new WaterCreature(); // replace with your class name
                ArrayList<Integer> stats = obj.getWaterStats(x);


            }
        }


    }
}
