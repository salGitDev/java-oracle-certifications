package arraylist;
import java.util.List;
import java.util.ArrayList;
public class ArrayLists extends Object {

    /*
    AGENDA
    1. Creating ArrayList
    2. Using ArrayList
    3. Wrapper Classes
    4. Autoboxing
    5. Converting between array and list
    6. Sorting
    */
    public static void main (String[] args){

        //1. Creating ArrayList

        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>(10);
        ArrayList<Integer> list3 = new ArrayList<>(list2);
        List<Integer> parent = new ArrayList<Integer>();

        //2. Using an arraylist
        list1.add(120);
        list1.add(0, 10);
        list1.add(30);
        list1.add(40);
        System.out.println(list1);
        list1.remove(1);
       
        //ist1.remove(Object o);
        //ist1.remove(int index);
        
        System.out.println(list1);
        // list1.remove(new Integer(40)); this code is obsolate use the next line
        list1.remove(Integer.valueOf(40));
        //E set(int index, E new Element);
        list1.set(0, 150);
         
        System.out.println(list1.size());
        System.out.println(list1.isEmpty());
        //Raw arraylist accepting all types
        ArrayList allTypes = new ArrayList();
        allTypes.add(1); //int type
        allTypes.add(1.0); //double
        allTypes.add("Hi"); //String
        allTypes.add(true); //boolean
        System.out.println(allTypes);

        List<String> birds = new ArrayList<String>();
        birds.add("Chicken");
        birds.add("Sparrow");
        birds.add("Owl");
        System.out.println(birds);
        System.out.println(birds.isEmpty());
        birds.clear();
        System.out.println(birds);
        System.out.println(birds.isEmpty());
        System.out.println("27-11-2026 Classes extends Object");

        //boolean eeqals(Object object)

        List<String> one = new ArrayList<String>();
        List<String> two = new ArrayList<String>();
        System.out.println(one.equals(two));
        one.add("abc");
        one.add("bca");
        two.add("bca");
        two.add("abc");
        System.out.println(one);
        System.out.println(two);
        System.out.println(one.equals(two)); //false, content is the same but the order is different

        

        
    }
}