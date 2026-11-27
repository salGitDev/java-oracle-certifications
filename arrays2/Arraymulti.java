package arrays2;
public class Arraymulti {
    public static void main (String args[]){
        int[][]vars1; //2d array of vars1
        int vars2 [][]; //2d array of vars2
        int [] vars3 [];
        int vars4[], vars[];
        int[] vars6[], vars7[][];
        
        /* 
        String[][] rectangle = new String[3][2];

            Column 0         Column 1
..............................................
Row 0        null             null
..............................................
Row 1        null             null
..............................................
Row 2        null             null
        */
       String[][] rectangle = new String[3][2];

       rectangle[0] = new String[]{"Saffie", "Rigba"};
       rectangle[1] = new String[]{"Emmah", "Satu"};
       rectangle[2] = new String[]{"Isha", "Isata"};

      
       for (int i = 0; i < rectangle.length; i++){
        for (int j = 0; j < rectangle[1].length; j++){
            System.out.print(rectangle[i][j] + "\t");


        }
        System.out.println();

        {
     String[][] girlfriends = new String[3][2];

       girlfriends[0] = new String[]{"Saffie1", "Rigba2"};
       girlfriends[1] = new String[]{"Emmah3", "Satu4"};
       girlfriends[2] = new String[]{"Isha5", "Isata6"}; 
       for (String[] girlfriend : girlfriends){
        for (String galfriend : girlfriend){
            System.out.print(galfriend + "\t");
        }
       // System.out.println();

       }
        }
        
       }
    }
    


}