 import java.util.Scanner;
class basic{
public static void main(String args[]){
Scanner scanner = new Scanner(System.in);
int age =19;
String name = " Manasa";
double CGPA= 89.9;
int a=20;
int b=49;
int sum =a+b;
System.out.println("Age"+age);
System.out.println("Name"+name);
System.out.println("CGPA"+CGPA);
System.out.println("Sum"+sum);
System.out.println("Enter your name");
String n =scanner.nextLine();
System.out.println("Hello"+n);
System.out.println("Enter your age");
int an=scanner.nextInt();
System.out.println("your age is"+an);
System.out.println("marks1");
int marks1=scanner.nextInt();
System.out.println("marks2");
int marks2=scanner.nextInt();
System.out.println("marks3");
int marks3=scanner.nextInt();
int total= marks1+marks2+marks3;
System.out.println("Total marks: "+total);
}
}

