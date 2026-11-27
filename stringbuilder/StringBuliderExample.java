package stringbuilder;
public class StringBuliderExample {
    public static void main (String args[]){

        System.out.println("Hi");


        /*
        AGENDA
        1. What is stringBuilder?
        2. Mutability and Chaining
        3. Creating Stringbuilder objects
        4. Important stringbuilder methods
        5. StringBuilder Vs StringBuffer
        6. Understanding Equality
        */

       
        {
          //  Weired behaviour
          
          String s = "Aakash";
          String alpha = "";
          for (char current = 'a'; current <= 'z'; current++){
            alpha += current;
            System.out.println(alpha);
          }

        }
         {
          //  1. What is stringBuilder?
          System.out.println("Stable for loop");
          System.out.println("Stable for loop");
          System.out.println("Stable for loop");
          System.out.println("Stable for loop");
          String s = "Aakash";
          String alpha = "";
          for (char current = 'a'; current <= 'z'; current++)
            alpha += current;
            System.out.println(alpha);
          

        }
        {
            System.out.println("String Builder code below");
            StringBuilder alphaMax = new StringBuilder();
            for (char current = 'a'; current <= 'z'; current++)
            alphaMax.append(current);
            System.out.println(alphaMax);
            StringBuilder sb = new StringBuilder("start");
            sb.append("+middle");
            StringBuilder same = sb.append("+end");
            System.out.println(sb);
            System.out.println(same);
          
        }
        {
          StringBuilder a = new StringBuilder("abc");
          StringBuilder b = a.append("de");
          b = b.append("f").append("g");
          System.out.println(a); //expected abcdefg no new obj or string are created
          System.out.println(b);  //expected abcdefg no new obj or string are created
      
        }
        {
          //3rd way of creating a StringBuilder
          //StringBuilder has a default capacity of 16
          //StringBuilder capacity is dynamic because if you go beyond the specify capacity it will grow to accommodate the newly added data
          StringBuilder s3 = new StringBuilder(10);


        }
    }
}