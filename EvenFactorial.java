class EvenFactorial { public static void main(String[] args) {
long fact;
System.out.println("Factorial of Even Numbers from 1 to 20");
for (int i = 2; i <= 20; i = i + 2) {
fact = 1;
for (int j = 1; j <= i; j++) {
fact = fact * j;
}
System.out.println("Factorial of " + i + " = " + fact);
}
}
}
