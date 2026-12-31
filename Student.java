class Student {
    public static void main(String[] args) {

        int s1 = 80;
        int s2 = 70;
        int s3 = 60;
        int s4 = 90;

        int total = s1 + s2 + s3 + s4;
        int avg = total / 4;

        System.out.println("Marks of 4 Subjects");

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
    }
}

