import java.util.*;
class MaxString {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String num = sc.nextLine();
        int digit = sc.nextInt();
        char d = (char)(digit + '0');
        String max = "";
        for (int i = 0; i < num.length() ; i++){
            if (num.charAt(i) == d){
                String temp = num.substring(0,i) + num.substring(i+1);
                if (temp.compareTo(max) > 0){
                    max = temp;
                }
                
            }
        }
        System.out.println(max);
    }
}