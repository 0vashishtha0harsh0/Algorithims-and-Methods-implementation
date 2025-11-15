// NAIVE STRING MATCHING......
import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        // String text = "0000100010010";
        // String pattern = "10001";
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter the text : ");
        String text = scanner.nextLine();
        
        System.out.println("Enter the Pattern : ");
        String pattern = scanner.nextLine();
        
        for(int shift = 0; shift<= text.length() - pattern.length(); shift++){
            int i;
            
        for(i=0;i<pattern.length();i++){
            if(text.charAt(shift+i) != pattern.charAt(i)){
                break;
            }
        }
        if(i == pattern.length()){
            System.out.println("Shift occurs at position "+shift);        
            
        }
        } 
    }
}