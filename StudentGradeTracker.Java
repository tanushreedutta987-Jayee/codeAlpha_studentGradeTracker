import java.util.Scanner;
public class StudentGradeTracker{
    public static void main(String[] args){
    Scanner sc = new Scanner(System.in) ;
    System.out.print("Enter number of students: ");
    int n = sc.nextInt() ;

    String[] name = new String[n];
    int[] marks = new int[n];
    int total = 0;

    int highest;
    int lowest;
    for (int i = 0; i<n; i++){
        sc.nextLine();

        System.out.print("Enter student name : ");
        name[i] = sc.nextLine();

        System.out.print("Enter marks:  ");
        marks[i] = sc.nextInt();
        total += marks[i];
    }
    highest = marks[0];
    lowest = marks[0];
    for (int i = 1; i < n; i++ ){
        if (marks[i] > highest){
            highest = marks[i];
        }
        if (marks[i] < lowest){
            lowest = marks[i];
        }
    }
    double average = (double) total / n;

    System.out.println("-----student Report------");

    for (int i = 0; i < n; i++){
        String grade = "";
        String result = "";

        if(marks[i] >= 90)
            grade = "A+";
        
        else if(marks[i] >= 80)
            grade = "A";
        
        else if(marks[i] >= 70)
            grade = "B";
        
        else if(marks[i] >= 60)
            grade = "C";
        
        else if(marks[i] >= 50)
            grade = "D";
        
        else 
            grade = "F";
        
         if(marks[i] >= 40){
            result = "Pass";
          } else {
            result = "Fail";
          }
          System.out.println("Name : " + name[i]);
           System.out.println("Marks : " + marks[i]);
            System.out.println("Grade : " + grade);
             System.out.println("Result : " + result);

        System.out.println("----------------");
    }
     System.out.println("Average Marks = " + average);
      System.out.println("Highest Marks = " + highest);
       System.out.println("Lowest Marks = " + lowest);
       sc.close();
    }
}