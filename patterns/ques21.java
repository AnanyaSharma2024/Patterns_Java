package patterns;

public class ques21 {
    public static void main(String[] args){
    int n = 5;
    int row = 1;
    int space = 2 * n - 3;
    int star = 1;
    while(row <= n){
        // STAR
        int i = 1;
        while(i <=star){
            System.out.print("*");
            i++;
        }
        // SPACE
    int j = 1;
    while(j <=space){
        System.out.print(" ");
        j++;
    }
    // STAR
    int k = 1;
    // EK EXTRA SPACE HATANE KE LIYE 
    if(row == n){
        k = 2;
    }
    while(k<=star){
        System.out.print("*");
        k++;
    }
    // NEXT ROW PREP
    row++;
    System.out.println();
    star++;
    space -= 2;
    }
    }  
}
 