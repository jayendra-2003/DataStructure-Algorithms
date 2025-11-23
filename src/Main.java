//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String str="carrying";
        String result="";
        String s="";
        String e="";
        int index=0;
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            if(ch=='a' || ch=='e' || ch=='i'|| ch=='o' || ch=='u' || ch=='A'|| ch=='E'|| ch=='I' || ch=='O' || ch=='U'){
                s+=ch;
                index=i;
                break;
            }else{
                e+=ch;
            }
        }
       String word=startingIdex(index,str);
        System.out.println(word+e);
    }
    static String startingIdex(int ind,String str){
        String result="";
        for(int j=ind;j<str.length();j++){
            char ch = str.charAt(j);
            result+=ch;
        }
       return result;
    }
}