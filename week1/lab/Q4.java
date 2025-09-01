import java.util.*;
public class Q4{
    public static int getLength(String s){
        int c=0;try{while(true){s.charAt(c);c++;}}catch(Exception e){}return c;
    }
    public static String[] customSplit(String text){
        int len=getLength(text),spaces=1;
        for(int i=0;i<len;i++)if(text.charAt(i)==' ')spaces++;
        String[] words=new String[spaces];int wi=0;StringBuilder sb=new StringBuilder();
        for(int i=0;i<len;i++){
            char c=text.charAt(i);
            if(c==' '){words[wi++]=sb.toString();sb.setLength(0);}
            else sb.append(c);
        }
        words[wi]=sb.toString();return words;
    }
    public static String[][] getWordLengths(String[] words){
        String[][] arr=new String[words.length][2];
        for(int i=0;i<words.length;i++){
            arr[i][0]=words[i];
            arr[i][1]=String.valueOf(getLength(words[i]));
        }
        return arr;
    }
    public static int[] findShortestLongest(String[][] table){
        int min=Integer.MAX_VALUE,max=Integer.MIN_VALUE;
        for(String[] row:table){
            int len=Integer.valueOf(row[1]);
            if(len<min)min=len;
            if(len>max)max=len;
        }
        return new int[]{min,max};
    }
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input=sc.nextLine();
        String[] words=customSplit(input);
        String[][] table=getWordLengths(words);
        int[] result=findShortestLongest(table);
        System.out.println("\nWord\tLength");
        for(String[] row:table)System.out.println(row[0]+"\t"+row[1]);
        System.out.println("\nShortest length: "+result[0]);
        System.out.println("Longest length: "+result[1]);
        sc.close();
    }
}
