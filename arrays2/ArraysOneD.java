package arrays2;

import java.util.Arrays;

public class ArraysOneD {
    public static void main (String args[]){
        System.out.println("Hello, from arrays");
    
        /*
        AGENDA
        1. Creating an Array
        2. Using an Array
        3. Sorting
        4. Searching
        5. Varags
        6. Multidimensional Arrays
        */
       {
        // 1. Creating an Array
        int numbers[] = new int[10];
        int [] numbers2 = new int[] {40, 50, 60};
        int [] numbers3 = {1, 2, 3};

        System.out.println(numbers[0]);
        System.out.println(numbers);
        int[] ids, types;
        int id1[], type1;
        System.out.println(numbers.getClass().getSimpleName());
        //System.out.println(types.getClass().getSimpleName());
        String[] bugs = {"Cricket", "Beetle", "Ladybug"};
        String[] alias = bugs;
        System.out.println(bugs.equals(alias));
        System.out.println(bugs.toString());
       
       String[] strings = {"aakash"};
       Object[] objects = strings;
       String[] ageinStrings = (String[])objects;
       //ojbects[0] = new StringBuilder();  will not compile
       System.out.println(numbers2[1]);
       System.out.println(numbers2.length);
       for (int i = 0; i < numbers.length; i++){
        numbers[i] = i + 5;

       }
       System.out.println(Arrays.toString(numbers));
       }

       //start
       
{
//3. Sorting 
//3.1 tim sort technique: ie merge + insertion sort - a table sorting algorithm for reference types 
// 3.2 dual pivot quick sort suitable for primitive types 
// sort all the elements in the array 
int sortNumbers[] = {6, 9, 1};
Arrays.sort(sortNumbers);
System.out.println(Arrays.toString(sortNumbers));

//sort on specific index
Arrays.sort(sortNumbers, 1, 3);  
System.out.println(Arrays.toString(sortNumbers));
//weired scenarios when numbers are strings eg

String[] strings = {"10", "9", "100"};
Arrays.sort(strings);
System.out.println(Arrays.toString(strings)); //expected output 100, 10, 9
}

{
//4. searching 
int[] number4 = {2, 4, 6};
System.out.println("The binary search of 4 returns: " + Arrays.binarySearch(number4, 4) + " position");
System.out.println(Arrays.binarySearch(number4, 8)); //if 8 is to be present in the sorted arr it will be position 3 and not and not found caused a -3 and a length -1
System.out.println(Arrays.binarySearch(number4, 1)); // 

}

{
//5. Varags
}

{
//6. Multidimensional Arrays

}
       

       //end

    }
}