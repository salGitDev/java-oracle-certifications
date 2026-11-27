package arraylist;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
public class Wrapperclasses extends Object {
    public static void main (String args[]){
        Integer i = new Integer(10);
        int x = i.intValue();
        System.out.println(x);
        System.out.println("autoboxing is applied below");
        Integer j = new Integer(20);
        int y = j;
        System.out.println(y);

        //A string to an integer

        String s = "123";
        int pritimitive = Integer.parseInt(s);
        System.out.println(pritimitive);
       Integer wrapper = Integer.valueOf(pritimitive);
       System.out.println(wrapper);
       ArrayList<Integer> heights = new ArrayList<Integer>();
       heights.add(null);
       System.out.println("See null below!");
       System.out.println(heights.get(0));

       ArrayList<Integer> list1 = new ArrayList<>();
        list1.add(120);
        list1.add(0, 10);
        list1.add(30);
        list1.add(40);
        System.out.println(list1);
        for (int list : list1){
            System.out.println(list);
        }
        System.out.println("Array calls");

        for (int ii = 0; ii < list1.size(); ii++){
            System.out.println(list1.get(ii));
        }
        System.out.println("Landa fxn intruduced");
        list1.forEach(consumer -> System.out.println(consumer));

        ArrayList<String> cats = new ArrayList<String>();
        cats.add("Cat");
        cats.add("Lion");
        cats.add("Tiger");
        cats.add("Jagua");
        cats.add("Leopard");
        cats.add("Chettah");
        System.out.println("cat string get printed below");
        String catString[] = cats.toArray(new String[0]);
        System.out.println(java.util.Arrays.toString(catString));
       // System.out.println(Arrays.toString(catString));
        String[] birdsA = {"Hawk", "Robin"};
        List<String> birdsBackedList = java.util.Arrays.asList(birdsA);
        //System.out.println(birdsBackedList.size());
        birdsBackedList.set(0, "test");
        System.out.println(birdsBackedList);

        List<Integer> asList = java.util.Arrays.asList(50, 2, 100, 4, 10);
        Collections.sort(asList);
        System.out.println(asList);
    
        

    
    }
}