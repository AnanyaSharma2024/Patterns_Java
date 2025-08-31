package patterns;

public class ques17 {
    public static void main(String[] args) {
        int n = 7;
    int row = 1;
    int space = 1;  
    int star = n/2;  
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
    while(k<=star){
        System.out.print("*");
        k++;
    }
    //MIRRORING
    if(row <= (n/2)){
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
