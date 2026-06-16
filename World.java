//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static int number;
    static int minInclusive = 1;
    static int maxExclusive = 7;

    public static void main(String[] args) {

        System.out.println("Welcome to _____!");
        Input.waitForUserToPressEnter("Enter To Start");





        number = MyRandom.randomInt(minInclusive, maxExclusive);
        System.out.println(number);










    }
}