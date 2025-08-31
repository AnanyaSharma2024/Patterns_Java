package patterns;

public class ques8 {
    public static void main(String[] args) {
        int n = 5;
        int i = 0;
        while(i < n){// OUTER LOOP
            // CONTROL ROWS
            int j  = 0;
            while(j < n){// INNER LOOP
                // CONTROL COLUMNS
                if(i==j || i+j==n-1){
                    System.out.print("*");
                }
                else{
                    System.out.print(" ");
                }
                j++;// MOVE TO THE NEXT COLUMN
            }
            System.out.println();//  MOVE TO THE NEXT ROW
            i++;// MOVE TO THE NEXT ROW INDEX
        }
    }
}
