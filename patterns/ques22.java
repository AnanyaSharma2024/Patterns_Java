package patterns;

public class ques22 {
    public static void main(String[] args){
    int n = 5;
    int row = 1;
    int space = -1; // DEKHO IDHAR 
    int star = n;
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
    // EK EXTRA SPACE HATANE KE LIYE 
    int k = 1;
    if(row ==1 ){
        k = 2;
    }
    // STAR
    while(k<=star){
        System.out.print("*");
        k++;
    }
    // NEXT ROW PREP
    row++;
    System.out.println();
    star--;
    space += 2;
    }
}
}
