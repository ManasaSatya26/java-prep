
class easy{
public static void main(String args[]){
    //even and odd
    int n= 8;
if(n%2==0)
System.out.println("even");
else
System.out.println("odd");

//largest number
int a=10;
int b=20;
if(a>b)
System.out.println("a");
else
System.out.println("b");
//positive or negative or zero
int c=4;
if(c>0)
System.out.println("positive");
else if(c<0)
System.out.println("negative");
else
System.out.println("zero");
//weak days
int d=3;
switch(d){
case 1:
System.out.println("Monday");
break;
case 2:
System.out.println("Tuesday");
break;
case 3:
System.out.println("Wednesday");
break;
case 4:
System.out.println("Thursday");
break;
case 5:
System.out.println("Friday");
break;
case 6:
System.out.println("Saturday");
break;
case 7:
System.out.println("Sunday");
break;
default:
    System.out.println("enter valid number");
}
//print 1 to 20 numbers
int i=1;
while(i<=20){
System.out.println(i);
i++;
}
}
}

class moderate{
     public static void main(String args[]){
        //find largest of three numbers
        int x=29;
        int y=45;
        int z=20;
        if(x>y &&x>z)
        System.out.println("largest is:"+x);
        else if(y>z)
        System.out.println("largest is:"+y );
        else
        System.out.println("largest is:"+z);
        //grades of students
        int m1=90;
int m2=38;
int m3=49;
int m4=59;
int m5=89;
int total =m1+m2+m3+m4+m5;
double percentage =(total/500)*100;
if(percentage>=90)
System.out.println("Grade A");
else if(percentage>=80)
System.out.println("Grade B");
else if(percentage>=70)
System.out.println("Grade C");
else
System.out.println("Grade D");
//multiplication table
int num=5;
int i=1;
while(i<=10){
    System.out.println(num+"*"+i +"="+(num*i));
    i++;
}
//
int num1=2;

int j=1;
while(j<=10){
int summ=num1+j;
j++;
System.out.println("sum:"+summ);
     }
     //calculator using switch case
     int m=29;
     int n=38;
     char op='+';
     switch(op){
        
        case '+':
        System.out.println("addition"+(m+n));
        break;
        case '-':
        System.out.println("subtraction"+(m-n));
        break;
        case '*':
        System.out.println("multiplication"+(m*n));
        break;
        case '/':
        System.out.println("division"+(m/n));
        break;
        default:
            System.out.println("enter valid operator");

     }
     class Hard{
        public static void main(String args[]){
            //reverse digit
         
        }

     }
}
}