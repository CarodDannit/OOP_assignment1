import java.util.Scanner;

public class ShapeArea {
    static Scanner input = new Scanner(System.in);

    public static void main(String[] args) {
        boolean toContinue;
        do { 
            int option = chooseShape();
            double length = inputLength(option);
            double area = calcArea(option, length);
            displayArea(option, area);

            toContinue = checkContinue();
        } while (toContinue);
        
        input.close();
    }

    public static boolean checkContinue(){
        System.out.print("Do you want to continue? (y/n): ");
        char toContinue = input.next().toLowerCase().charAt(0);

        return toContinue == 'y';
    }

    public static int chooseShape(){
        
        int opt;
        do { 
            
            System.out.println("Square:1, Circle:2, Hexagon:3\n");
            System.out.print("Select shape to find area: ");
            opt = input.nextInt();
            if(opt <= 0 || opt >= 4){
                System.out.println("invalid input! try again\n");
            }
        } while (opt <= 0 || opt >= 4);
        
        return opt;
    }

    public static double inputLength(int opt){
       
        double length;
        do {
            if (opt == 1) {
                System.out.print("length for a side of square (cm): ");
            } else if (opt == 2) {
                System.out.print("diameter for a circle (cm): ");
            } else {
                System.out.print("length for a side of a hexagon (cm): ");
            }

            length = input.nextDouble();

            if(length < 0){
                System.out.println("invalid input! try again\n");
            }
        } while (length < 0);
        
        return length;
    }

    public static double calcArea(int opt, double length){
        double area;
        if(opt == 1) area = length * length; 
        else if(opt == 2) area = 3.142 * Math.pow(length / 2, 2);
        else area = (3 * Math.sqrt(3) * (length * length)) / 2;

        return area;
    }

    public static void displayArea(int opt, double area){
        if(opt == 1) {
            System.out.printf("Area of square: %.2f cm^2\n", area);
        }
        else if(opt == 2){
            System.out.printf("Area of circle: %.2f cm^2\n", area);
        }
        else {
            System.out.printf("Area of hexagon: %.2f cm^2\n", area);
        }

    }
}
