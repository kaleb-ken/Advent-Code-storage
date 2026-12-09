// -- Imports --
package Day2;
import java.util.Scanner;
import java.util.List;


public class Main {
    public static void main(String[] args){
        
        // -- Gaining input --
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter robot instructions (type 'done' to finish):");
        String inpuString = scanner.nextLine();
        scanner.close();

        List<Character> instructions = inpuString.chars().mapToObj(c -> (char) c).toList();

        MoveCounter distance = new MoveCounter(instructions);

        distance.RearrangeForMax();

        System.out.println(distance.runInstruction());
       
    }
}
