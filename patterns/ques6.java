package patterns;

public class ques6 {
    public static void main(String[] args) {
    int n = 5;
    int star = n;
    int space = 0 ;
    int row = 1;
    while(row<=n){
            // SPACE
            int i=1;
            while(i<=space){
                System.out.print(" ");
                i++;
            }
            // STAR
            int j=1;
            while(j <= star){
                System.out.print("*");
                j++;
            }
            row++;
            star--;
            space +=2;
            System.out.println();
       }
    } 
}
