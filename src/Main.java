import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        enum Seasons {SPRING, AUTUMN, SUMMER, WINTER}

        Seasons season = Seasons.valueOf(scanner.nextLine());

        int temperature = switch(season){
            case SPRING, AUTUMN -> 5;
            case SUMMER -> 37;
            case WINTER -> 1;
            default -> 0;
        };

        System.out.println(temperature);


    }
}
