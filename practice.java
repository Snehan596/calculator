import java.util.*;
public class practice
{
    public static void main(String args[])
   {
        
      Scanner sc=new Scanner(System.in);
        /*  System.out.println("do you want to continue");
         System.out.println("1.yes");
         System.out.println("2.no");
         */
        int num=1;
         
          loop(num);
   }
        static void loop(int num)
  {
         while(num==1)
         {   
         if(num==1)
     {
            
       Scanner sc=new Scanner(System.in);
       System.out.println("\t\t CALCULATOR");
       System.out.println("--------------------------------------------------------");
       int a,b,c,operation;
       System.out.println("enter the number:");
       a=sc.nextInt();
       System.out.println("enter the number");
       b=sc.nextInt();
       System.out.println("choose the operation");
       System.out.println("1.add");
       System.out.println("2.sub");
       System.out.println("3.mul");
       System.out.println("4.div");
       System.out.print("choice:\t");
       operation=sc.nextInt();
       switch(operation)
       {
         case 1:
            c=a+b;
            System.out.println("value:"+c);
            break;
         case 2:
            c=a-b;
            System.out.println("value;"+c);
            break;
         case 3:
            c=a*b;
            System.out.println("value:"+c);
            break;
         case 4:
            c=a/b;
            System.out.println("value:"+c);
            break;
         }
         System.out.println("program ends");
         System.out.println();
         System.out.println("do you want to continue?");
         System.out.println("1.yes");
         System.out.println("2.no");
         System.out.print("enter:\t");
         num=sc.nextInt();
      } 
         }
         System.out.println("\t\tEnd");
         System.out.println("---------------------------------------");
   }
      /*public static void main(String args[])
   {
        
      Scanner sc=new Scanner(System.in);
        /*  System.out.println("do you want to continue");
         System.out.println("1.yes");
         System.out.println("2.no");
         */
        /*int num=sc.nextInt();
         
          loop(num);*/
   }

     

