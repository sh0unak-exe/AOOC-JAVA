import java.util.Scanner;

class ScanStudent { public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Enter marks of 4 Subjects:");

    System.out.print("Enter S1 marks: ");
    int s1 = sc.nextInt();

    System.out.print("Enter S2 marks: ");
    int s2 = sc.nextInt();

    System.out.print("Enter S3 marks: ");
    int s3 = sc.nextInt();

    System.out.print("Enter S4 marks: ");
    int s4 = sc.nextInt();

    int total = s1 + s2 + s3 + s4;

    int avg = total / 4;

    System.out.println("\nMarks of 4 Subjects");

    System.out.println("S1 = " + s1);
    System.out.println("S2 = " + s2);
    System.out.println("S3 = " + s3);
    System.out.println("S4 = " + s4);

    System.out.println("Total = " + total);
    System.out.println("Average = " + avg);

    if (avg >= 75) {
        System.out.println("Distinction");
    }
    else if (avg >= 60) {
        System.out.println("Average");
    }
    else if (avg >= 35) {
        System.out.println("Pass");
    }
    else {
        System.out.println("Fail");
    }

    sc.close();
}


}
