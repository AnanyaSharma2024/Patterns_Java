package patterns;

public class ques19 {
    public static void main(String[] args) {
    int n = 7;
    int row = 1;
    int space = -1; //DEKHO   
    int star = n/2+1;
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
    //EXTRA STAR HANDLING
    int k=1;
    if(row == 1 || row == n){
        k = 2;
    }
    while(k<=star){
        System.out.print("*");
        k++;
    }
    // MIRROR (HORIZONTAL)
    if(row < n/2){
        star--; 
        space +=2;
    }
    else{
        star++;
        space -= 2;
    }
    // NEXT ROW PREP
    row++;
    System.out.println();
    }
    }
}
