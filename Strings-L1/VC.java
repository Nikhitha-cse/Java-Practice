import java.util.*;
public class VC {
    public static void main(String[] args) {
        String s="Java123@Programming";
        int vc=0;
        int cc=0;
        for(int i=0;i<s.length();i++) {
            char ch=Character.toLowerCase(s.charAt(i));
            if(Character.isLetter(ch)) {
                if(ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u') {
                    vc++;
                } else{
                    cc++;
                }
            }
        }
        System.out.println("VC: " + vc + " AND " + "CC: " + cc);

    }
}