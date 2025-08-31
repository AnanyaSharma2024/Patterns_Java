package patterns;

public class ques1 {
    public static void main(String[] args){
        int n = 5; 
        int row = 1;
        int star = n;
        while(row<=n){
            int i = 1;
            // STAR PRINTING
            while(i<=star){
            System.out.print("*");
            i++;
        }
        row++; // ROW KA INDEX BHAD RHA H IDHAR 
        System.out.println(); //NEXT ROW PR JAA RHE H 
        }
    }
}
