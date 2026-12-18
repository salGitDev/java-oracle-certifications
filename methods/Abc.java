package methods;
public class Abc {
/*
AGENDA
1. Methods in Java
2. Operational Specifiers
3. Return Type
4. Parameters
5. Operational Execptional List
6. Method Body
7. Varargs
*/
public void walk1(){}
 //default void walk2(){} keyword is use only on interfaces
//void public walk3(){}
// Optional Modifiers: static, abstract, final, synchronized, native, strictfp
public final void walk2(){}
int add (int a, int b){
    return 0;
}
void trick1(){return;} //valid
//void trick2(){return 0;} invalid
//void trick3(){return true;} invalid
//void trick4(){return null;} invalid
boolean check(int a) throws InterruptedException {
    if (a == 5) return true;
    return false;
}
public String name(String name){
    String $3 = "Hi";
    return "Hello " + name + $3;

}
void method1() throws ArrayIndexOutOfBoundsException{
    walk7(1, 2, 3, 4, 5);
}
//int will not return long
void walk7(int... nums){
    System.out.println(nums[0]);
}
    public static void main(String[] args) {
         Abc obj = new Abc();
        obj.method1();
        
    }
}