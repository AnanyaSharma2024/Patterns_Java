package patterns;

public class ques16 {
    public static void main(String[] args) {
        int n=5;
    int row=1;
    int space=n-1;
    int star=n;
    while(row<=2*n-1){
        //SPACE
        int i=1;
        while (i<=space) { 
            System.out.print("  ");
            i++;
        }
        //STAR
        int j=1;
        while (j<=star) { 
            System.out.print("* ");
            j++;
        }
        //MIRRORING
        if (row<n) {
            space--;
            star--;
        }
        else{
            star++;
            space++;
        }
        System.out.println();
        row++;
        }
    }
}
