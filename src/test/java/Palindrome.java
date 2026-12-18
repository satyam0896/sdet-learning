public class Palindrome {


    public static boolean checkPalindrome(String str){
        String tStr = "";

        for(int i=0;i<str.length();i++){
            tStr = str.charAt(i) + tStr;
        }
        if(tStr.equals(str)) {
            return true;
        }
        return false;
    }

    public static void main(String[] args){
        System.out.println(" is palindrome "+ checkPalindrome(""));
    }
}
