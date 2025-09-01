import java.util.*;
public class Q6{
    public static String checkChar(char c){
        if(c>='A'&&c<='Z')c=(char)(c+32);
        if(c>='a'&&c<='z'){
            if(c=='a'||c=='e'||c=='i'||c=='o'||c=='u')return "Vowel";
            else return "Consonant";
        }
        return "Not a Letter";
    }
    public static String[][] classify(String text){
        String[][] arr=new String[text.length()][2];
        for(int i=0;i<text.length();i++){
            char ch=text.charAt(i);
            arr[i][0]=String.valueOf(ch);
            arr[i][1]=checkChar(ch);
        }
        return arr;
    }
    public static void displayTable(String[][] arr){
        System.out.println("Char\tType");
        for(String[] row:arr)System.out.println(row[0]+"\t"+row[1]);
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input=sc.nextLine();
        String[][] result=classify(input);
        displayTable(result);
        sc.close();
    }
}
