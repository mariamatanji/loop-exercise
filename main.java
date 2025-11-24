import java.util.Scanner;

public class ProblemsSolved {
   public static void main(String[] args) {
      Scanner scnr = new Scanner(System.in);
		int problemsSolved;

      problemsSolved = scnr.nextInt();  // The first integer is read

      while (problemsSolved != -99) {
         
         //problemsSolved = scnr.nextInt();
          
      
      if (problemsSolved >= 50){
           
           System.out.println("Well done");
           
           }else{
System.out.println("Needs more work");
}
problemsSolved = scnr.nextInt();
}
   }
}
