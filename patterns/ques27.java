package patterns;

public class ques27 {
     public static void main(String[] args) {
    int n = 5;
    int start =1;
        int row = 1;
        int star = 1;
        int space = n - 1;
        
        while(row<=n){
            // SPACE
            int i=1;
            while(i<=space){
                System.out.print(" ");
                i++;
                
            }
            // STAR
            int j=1;
            int count =1;
            while(j <= star){
                System.out.print(count);
                if(j<=star/2){
                     count++;
                }
                else{
                    count--;
                }
                j++;
            }
            row++;
            star +=2;
            space--;
            System.out.println();
       }
    }
}
