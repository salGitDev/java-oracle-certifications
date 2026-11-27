package stringbuilder;
public class Lion {
    public static void main (String args[]){
        Lion l1 = new Lion();
        Lion l2 = new Lion();
        Lion l3 = l1;

        System.out.println(l1 == l1); //true from the same object
        System.out.println(l1 == l2); // false ojbects created with new have difference reference
        System.out.println(l1.equals(l2)); //
        
        }
}