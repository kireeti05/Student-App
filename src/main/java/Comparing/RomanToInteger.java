package Comparing;

public class RomanToInteger {
    public static int translate(char c){
        switch(c){
            case 'I':
                return 1;
            case 'V':
                return 5;
            case 'X':
                return 10;
            case 'L':
                return 50;
            case 'C':
                return 100;
            case 'D':
                return 500;
            case 'M':
                return 1000;
        }
        return 0;
    }

    public static void main(String[] args){
        String roman = "MMXCVIII";
        int sum = 0;
        int cur = translate(roman.charAt(0));
        for(int i=1; i<roman.length(); i++){
            int next = translate(roman.charAt(i));
            if(cur<next){
                sum-=cur;
            }
            else{
                sum+=cur;
            }
            cur = next;
        }
        sum+=cur;
        System.out.println(sum);
    }
}
