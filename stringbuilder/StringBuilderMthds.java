package stringbuilder;
public class StringBuilderMthds {
    public static void main (String args[]){
        StringBuilder sb = new StringBuilder("animals");
        /*
        For StringBuilder we will cover
        1. charAt()
        2. indexOf()
        3. length()
        4. substring()
        */
       //1. charAt
       System.out.println("The charAt 0 is " + sb.charAt(0));

       //2. for Index check 4. Substring

       //3. length()
       int lengthOf = sb.length();
       System.out.println("sb length is " + lengthOf + ", and is a number");
       
       //4. substring();
       String sub = sb.substring(sb.indexOf("a"), sb.indexOf("al"));
       System.out.println("The Substring is " + sub);
       {
        //5. append()
        StringBuilder sb1 = new StringBuilder().append(1).append('c');
        sb1.append("-").append(true);
        System.out.println(sb1);

        //6. insert()
        StringBuilder sb2 = new StringBuilder("animals");
        sb2.insert(7, "_");
        sb2.insert(0, "_");
        sb2.insert(4, "_");
        System.out.println(sb2);
       }
       {
        //7. Delete
        StringBuilder s3 = new StringBuilder("abcdef");
        // delete(startIndex, endIndex -1)
        s3.delete(1, 3);
        System.out.println("s3 only remains " + s3); //adef ie from index (1 to 3 - 1)
       s3.reverse();
       System.out.println(s3);
       System.out.println(s3.getClass().getSimpleName());
       String x = s3.toString();
       System.out.println(x.getClass().getSimpleName());
       }
       {
        //StringBuilder Vs StringBuffer
       }
    }
} 