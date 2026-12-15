package chapter3examqs;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;
import java.util.Arrays;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.FormatStyle;
import java.time.Month;
import java.time.LocalDateTime;
import java.time.Period;

public class Ch3 {
/*
AGENDA
1. Chapter 3 summary
2. Expected Questions Discussion
from 2 above
1. Be alble to deter the output of code using String.
2. Be able to deter the output of code using StringBuilder.
3. Understand the difference between == and equals.
4. Be able to determine the output of code using arrays.
5. Be able to determine the output of code using ArrayList.
6. Recognise invalid uses of dates and times
*/
    public static void main(String[] args) {
        //Q1 what is the output of the following code? (Choose all that apply)
        /*
        A. 4 1
        B. 41
        C. 5
        D. 5 tuna
        E. 5tuna
        F. 51tuna
        G. The code does not compile ---ANS---
        */
       /*{
        int numFish = 4;
        String fishType = "tuna";
        String anotherFish = numFish + 1;
        System.out.println(anotherFish + " " + fishType);
        System.out.println(numFish + " " + 1);
       }*/

        //Q2. Whihch of the following are output by this code? (Choose all that apply)
        { //Ans AC autheor wrong
        String s = "Hello"; //L3
        String t = new String(s);
        if ("Hello".equals(s)) System.out.println("one");
        if (t == s) System.out.println("two");
        if (t.equals(s)) System.out.println("three");
        if ("Hello" == t) System.out.println("four");
        if ("Hello" == t) System.out.println("five");
        System.out.println("13-12-2026");
        }
        /*
        A. one
        B. two
        C. three
        D. four
        E. five
        F. the code does not compile
        */

        //Q3. Which are true statements? (Choose all that apply) 
        /*
        A. An immutable object can be modified.
        B. An immutable object cannot be modified. True
        C. An immutable object can be garbage collected
        D. An immutable object cannot be garbage collected. True
        E. String is immutable True
        F. StringBuffer is immutable.
        G. StringBuilder is immutable.
        BCE
        */
       //Q4. What is the result of the following code?
       {
        StringBuilder sb = new StringBuilder();
        sb.append("aaa").insert(1, "bb").insert(4, "ccc"); //1st output = aaa, second output = abbaa, 3rd output = abbaccca
        System.out.println(sb);
        /*
        A. abbaacc
        B. abbaccca  Ans
        C. bbaaacc
        D. bbaaccca
        E. An exception is thrown
        F. The code des not compile
        
        */
       }
       {
        /*Q5. What is the result of the following code?
        String s1 = "java";
        StringBuilder s2 = new StringBuilder("java");
        if (s1 == s2)
            System.out.println("1");
        if (s1.equals(s2))
            System.out.println("2");
        
        A. 1 B. 2. C. 12 D. No output is printed E. An exception is thrown F. The code does not compile ANS F
        */
       }

       {
        //Q6. What is the result of the following code?
        //Check the Lion.java class file
       }

       {
        //Q7. Which are the results of the following code? (Choose all that apply)
        /*String letters = "abcdef";
        System.out.println(letters.length());
        System.out.println(letters.charAt(3));
        System.out.println(letters.charAt(6));*/
        //A. 5 B. 6 C. c D. d E. An exception is thrown. F. The code does not compile BDE
       }
       {
        //Q8. Which are the results of the following code? (Choose all that apply)
        String numbers = "012345678";
        System.out.println(numbers.substring(1, 3)); //12
        System.out.println(numbers.substring(7, 7)); //""
        System.out.println(numbers.substring(7)); //78
        //A. 12 B. 123 C. 7. D. 78 E. A blank line. F. An exception is thrown G. The code does not compile
       }
       {
        //Q9. Whait is the result of the following code?
        String s = "purr";
        s.toUpperCase();
        s.trim();
        s.substring(1, 3);
        s += " two";
        System.out.println(s.length());
        System.out.println(s);
        //A. 2 B. 4 C. 8 D. 10 E. An exception is thrown. F. The code does not compile. ANS C

       }
       {
        //Q10. What is the results of the following code? (Choose all that apply)
        String a = "";
        a += 2; //L14
        a += 'c'; //L15
        a += false; //L16
        //in fact any data type added to the assignment will force it to be a string
        System.out.println(a);
        if (a == "2cfalse") System.out.println("==");
        if (a.equals("2cfalse")) System.out.println("equals");
        //A. Compile error on line 14.
        //B. Compile error on line 15.
        //C. Compile error on line 16.
        //D. Compile error on another line.
        //E. ==
        //F. equals
        //G. An exception is thrown

       }
       {
        //Q11.  What is the result of the following code?
        /*int total = 0;
        StringBuilder letters = new StringBuilder("abcdefg");
        total += letters.substring(1, 2).length(); //b = 1
        total += letters.substring(6, 6).length(); //"" = 1 + 0
        total += letters.substring(6, 5).length(); //exception
        System.out.println(total);
        // A. 1 B. 2 C. 3 D. 7 E. An exception is thrown F. The code does not compile Ans E
*/
       }
       System.out.println("14-12-2026");
       {
        //Q12. What is the results of the following code? (Choose all that apply)
        StringBuilder numbers = new StringBuilder("0123456789");
        numbers.delete(2, 8); //0189
        numbers.append("_").insert(2, "+"); //0189- = 01+89-
        System.out.println(numbers);
        //A. 01+89- B. 012+9- C. 02+-9 D. 0123456789 E. An exception is thrown. F. The code does not compile.
       }

       {
        /* 
        //Q13. What is the result of the following code?
        StringBuilder b = "rumble";
        b.append(4).deleteCharAt(3).delete(3, b.length() - 1); //rumb4le
        System.out.println(b);*/
        //A. rum B. rum4 C. rumb4 D. rumble4 E. An exception is thrown. F. The code does not compile. ANS F.
    
       }
       {
        //Q14. Which of the following can replace line 4 to print "avaJ"? (Cooose all that apply)
       
        StringBuilder puzzle = new StringBuilder("Java");
        //INSERT CODE HERE L4
        System.out.println(puzzle);
    
        //A. puzzle.reverse();
        //B. puzzle.append("vaJ$").substring(0, 4);
        //C. puzzle.append("vaJ$").delete(0, 3).deleteCharAt(puzzle.length() - 1);
        //D. puzzle.append("vaJ$").delete(0, 3).deleteCharAt(puzzle.length());
        //E. None of the above. ANS AC

       }
       {
        //Q15. Which of these array declarations is not legal? (Choose all that apply)
        //A. int[][] scores = new int[5][];
        //B. Object[][] cubbies = new Object[][];
        //C. String beans[] = new beans[6];
        //D. java.util.Date[] dates[] = new java.util.Date[2][];
        //E. int[][] types = new int[];
        //F. int[][] java = new int[][]; ANS CEF
       }
       {
        //Q16. Which of these compile when replacing line 8? (Choose all that apply)
        char[]c = new char[2];
        //INSERT CODE HERE L8
        //A. int length = c.capacity;
         //B. int length = c.capacity();
        //C. int length = c.length; ANS C
        //D. int length = c.length();
        //E. int length = c.size;
        //F. int length = c.size();
        //G. None of the above.
        //System.out.println(length);
       }
       {
        //Q17. Which of these compile when replacing line 8 (Choose all that apply)
        ArrayList l = new ArrayList();
        //INSERT CODE HERE L8
        //A. int length = l.capacity; X
       //B. int length = l.capacity(); X
        //C. int length = l.length;
        //D. int length = l.length();
        //E. int length = l.size;  X
        int length = l.size(); 
        //G. None of the above. X ANS F
       }

       {
        //Q18. Which of the following are true? (Choose all that apply)
        //A. An array has a fixed size.T
        //B. An ArrayList has fixed size. F
        //C. An array allows multiple dimensions. T
        //D. An arrary is ordered. T
        //E. An ArrayList is ordered. T
        //F. An array is immutable. F
        //G. An ArrayList is immutable. F   ANS ACDE
       }

       {
        //Q19. Which of the following are true? (Choose all that apply)
        //A. Two arrays with the same content are equal. 
        //B. Two ArrayLists with the same content are equal. T
        //C. If you call remove(0) using an empty ArrayList object, it will compile successfully. T
        //D. If you call remove(0) using an empty ArrayList object, will run successfully.
        //E. None of the above. ANS BC


       }
       System.out.println("15-12-2026");
       {
        //Q20. What is the result of the following statements?
        List<String> list = new ArrayList<String>();
        list.add("one");
        list.add("two");
        //list.add(7); //L9 ANS D
        for (String s : list) System.out.println(s); //L10
        //A. onetwo B. onetwo7 C. onetwo followed by an exception D. Compile error on line 9. E. compile error on line 10.
       }
       {

         //Q21. What is the result of the following statements?
         System.out.println("Q21");
         ArrayList<Integer> values = new ArrayList<>();
         values.add(4);
         values.add(5);
         values.set(1, 6);
         values.remove(0);
         for (Integer v : values) System.out.print(v);
         //A. 4 B. 5 C. 6 D. 46 E. 45 F. An exception is thrown. G. The code does not compile. ANS C
       }

       {
        //Q22. What is the result of the following?
        System.out.println("\n");
        int[] random = {6, -4, 12, 0, -10};
        int x = 12;
        int y = Arrays.binarySearch(random, x);
        System.out.println(y);
        //A. 2 B. 4. C. 6 D. the result is undefined E. An exception is thrown F. The code does not compile.
       }

       {
       
          //Q23. What is the result of the following?
          List<Integer> list = Arrays.asList(10, 4, -1, 5); //L4
          Collections.sort(list); //L5
          Integer array[] = list.toArray(new Integer[4]); //L6
          System.out.println(array[0]); //ANS A
          //A. -1 B. 10 C. Compiler error on line 4. D. Compiler error on line 5 E. Compiler error on line. F. An exception is thrown.

          
       }

       {
         /*System.out.println("Q24 printed beloe");
         //Q24. What is the result of the following?
         String[] names = {"Tom", "Dick", "Harry"};
         List<String> list = names.asList(); //L7
         list.set(0, "Sue"); //L8
         System.out.println(names[0]);
         //A. Sue B. Tom C. Compiler error on line 7. D. Compiler error on line 8. E. An exception is thrown.
      */ }
      {
        
         //Q25. What is the result of the following?
         List<String> hex = Arrays.asList("30", "8", "3A", "FF");
         Collections.sort(hex);
         int x = Collections.binarySearch(hex, "8");
         int y = Collections.binarySearch(hex, "3A");
         int z = Collections.binarySearch(hex, "4F");
         System.out.println(x + " " + y + " " + z);
         //A. 0 1 -2 B. 0 1 -3 C. 2 1 -2 D. 2 1 -3 E. None of the above. F. The code doesn't compile. ANS D


    } 
    {
        System.out.println("Q25 printed beloe");
        //Q26. Which of the following are true statements about the following code? (Choose all tha apply)
        List<Integer> ages = new ArrayList<>();
        ages.add(Integer.parseInt("5"));
        ages.add(Integer.valueOf("6"));
        ages.add(7);
       // ages.add(null);
        for (int age : ages) System.out.println(age);
        //A. the code compiles.
        //B. the code throws a runtime exception.
        //C. Exactly one of the add statements uses autoboxing.
        //D. exactly two of the add statements use autoboxing
        //E. exactly three of the add statements use autoboxing ANS ABD
    }
    {
        System.out.println("Q27 printed beloe");
        //Q27. What is the result of the following?
        List<String> one = new ArrayList<String>();
        one.add("abc");
        List<String> two = new ArrayList<>();
        two.add("abc");
        if( one == two)
            System.out.println("A");
        else if (one.equals(two))
            System.out.println("B");
        else 
            System.out.println("C");
        //A. A B. B C. C D. An exception is thrown. E. The code does not compile ANS B.

                

    }
    {
    System.out.println("Q28 printed beloe");
    //Q28. Which of the following can be inserted into the blank to create a date of June 21, 2014? (Choose all taht apply)
    //check StartOfSummer class file
    }

    {
         
         //Q29. What is the output of the following code?
         LocalDate date = LocalDate.parse("2018-04-30", DateTimeFormatter.ISO_LOCAL_DATE);
         date.plusDays(2);
       //  date.plusHours(3);
         System.out.println(date.getYear() + " " + date.getMonth() + " " + date.getDayOfMonth());
         //A. 2018 APRIL 2 B. 2018 APRIL 30 C. 2018 MAY 2 D. Thee code does not compile. E. A runtime exception is thrown. ANS D.


    }
    {
        
        //Q30. What is the output of the following code?
       // LocalDate date = LocalDate.of(2018, Month.APRIL, 40);
        //System.out.println(date.getYear() + " " + date.getMonth() + date.getDayOfMonth());
        //A. 2018 APRIL 4
        //B. 2018 APRIL 30
        //C. 2018 MAY 10
        //D. Another date.
        //E. The code does not compile.
        //F. A runtime exception is thrown. ANS F.
    }

    {
        
        //Q31. What is the output of the following code?
        LocalDate date = LocalDate.of(2018, Month.APRIL, 30);
        date.plusDays(2);
        date.plusYears(3);
        System.out.println(date.getYear() + " " + date.getMonth() + " " + date.getDayOfMonth());
        //A. 2018 APRIL 2
        //B. 2018 APRIL 30
        //C. 2021 APRIL 2
        //D. 2021 APRIL 2
        //E. 2021 APRIL 30
        //F. 2021 MAY 2
        //G. A runtime exception is thrown ANS B
    }
    {
        System.out.println("Q32 printed beloe");
        LocalDateTime d = LocalDateTime.of(2015, 5, 10, 11, 22, 33);
        Period p = Period.of(1, 2, 3);
        d = d.minus(p);
        DateTimeFormatter f = DateTimeFormatter.ofLocalizedTime(FormatStyle.SHORT);
        System.out.println(d.format(f));
        //A.     3/7/14 11:22 AM
        //B.     5/10/15 11:22 AM
        //C.     3/7/14
        //D.     5/10/15
        //E.     11:22 AM
        //F. The code does not compile
        //G. A runtime exception is thrown. ANS E
    }

    {
        System.out.println("Q33 printed beloe");
        //Q33. What is the output of the following code?
        LocalDateTime d = LocalDateTime.of(2015, 5, 10, 11, 22, 33);
        Period p = Period.ofDays(1).ofYears(2);
        d = d.minus(p);
        DateTimeFormatter f = DateTimeFormatter.ofLocalizedDateTime(FormatStyle.SHORT);
        System.out.println(f.format(d));
        //A. 5/9/13 11:22 AM
        //B. 5/10/13 11:22 AM ANS B
        //C. 5/9/14
        //D. 5/10/14
        //E. The code does not compile.
        //F. A runtme exception is thrown.

    }
}
}