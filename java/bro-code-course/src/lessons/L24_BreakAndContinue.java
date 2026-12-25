package lessons;

public class L24_BreakAndContinue{
    public static void main(String[] args){

        for(int i = 0; i < 10; i++){
            if(i == 5){
                continue; // skips over 5
            } else if (i == 7){
                break; // stops at 7
            }
            System.out.print(i + " ");
        }
    }
}