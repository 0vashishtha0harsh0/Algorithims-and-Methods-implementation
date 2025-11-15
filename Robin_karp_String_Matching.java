// Robin Karp String Matching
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
        
        System.out.println("Enter the value of quoteint : ");
        int Quoteint = scanner.nextInt();
        int pat = Integer.parseInt(pattern);
        int valid_hit = pat % Quoteint;
        System.out.println(valid_hit);
        
        for(int i = 0; i<(text.length()-1);i++){
             String subString = text.substring(i,i+2);
             int num = Integer.parseInt(subString);
             int hit = num % Quoteint;
            System.out.println(subString + "mod" + Quoteint + "=" + hit);
             if(hit==valid_hit && num == pat ){
            System.out.println("Valid Hit Found at position "+ (i+1));
        }
        if(hit == valid_hit && num != pat){
            System.out.println("Superior hit found at position " + (i+1));
        } } } }
       