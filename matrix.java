import java.util.Scanner;

public class matrix { 
    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     double[] row1 = new double[2];
     double[] row2 = new double[2]; 
     System.out.println("Insert four numbers to create a matrix in order to find its determinant:");

  for (int i = 0; i < row1.length; i++) { //will iterate the given numbers and store at row1
     row1[i] = sc.nextDouble();
  }
  for (int i = 0; i < row2.length; i++) { // same process thinking
     row2[i] = sc.nextDouble();
  }
  System.out.println();

  double[][] matrix = {row1, row2}; // we will build our 2x2 matrix using the rows that the user created

  // print matrix in grid format
  for (double[] rows : matrix) { //we will show the chosen elements by iterating both rows, and each row its elements.
     for (double element : rows) {
        System.out.print(element + "\t");
     }
     System.out.println(); // move to next line after each row
  }
  System.out.print("The determinant of the given matrix is: ");
  System.out.print(determinant(matrix));//we call our method pluging in our matrix as an argument.

  sc.close();
}

static double determinant(double[][] matrix) { // method was used to find determinant
   double axd;
   double bxc; 
   double determinant; 
   axd = matrix[0][0] * matrix[1][1]; //using matrix as a given argument, we can find the specific elements 
   bxc = matrix[0][1] * matrix[1][0]; 
   determinant = axd - bxc; 
   return determinant; } 
}
