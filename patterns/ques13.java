package patterns;

public class ques13 {
    public static void main(String[] args){
        int n = 5;
        int row = 1;
        int star = 1;
        while(row<=2*n-1){
            // STAR
            int i=1;
            while(i<=star){
                System.out.print("*");
                i++;
            }
            // MIRRORING (HORIZONTAL)
            if(row<n){
                star++;
            }
            else{
                star--;
            }
            row++;
            System.out.println();
        }
       }
    }
    

