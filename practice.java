import java.util.*;
public class practice{
public static void main(String args[])
{
   Scanner sc=new Scanner(System.in);
   //char operation;
   
   int a,b,c;
   System.out.println("enter the number");
   a=sc.nextInt();
   System.out.println("enter the number");   
   b=sc.nextInt();
   System.out.println("enter the operation");
   char operation=sc.next().charAt(0);
   switch(operation)
   {
      case '+':
         c=a+b;
         System.out.println("value:"+c);
         break;
      case '-':
         c=a-b;
         System.out.println("value:"+c);
         break;
      case '*':
         c=a*b;
        System.out.println("value:"+c);
         break;
      case '/':
         c=a/b;
         System.out.println("value:"+c);
         break;

   }
}
}