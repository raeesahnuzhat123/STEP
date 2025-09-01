import java.util.*;
public class Q5{
    public static String checkChar(char c){
        if(c>='A'&&c<='Z')c=(char)(c+32);
        if(c>='a'&&c<='z'){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')return "Vowel";
            else return "Consonant";
        }
        return "Not";
    }
    public static int[] countVC(String text){
        int v=0,c=0;
        for(int i=0;i<text.length();i++){
            String res=checkChar(text.charAt(i));
            if(res.equals("Vowel"))v++;
            else if(res.equals("Consonant"))c++;
        }
        return new int[]{v,c};
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input=sc.nextLine();
        int[] result=countVC(input);
        System.out.println("Vowels: "+result[0]);
        System.out.println("Consonants: "+result[1]);
        sc.close();
    }
}
