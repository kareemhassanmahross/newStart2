package String;

import java.text.CharacterIterator;

public class textProcessor {
    public static void main(String[] args) {
//        countWords("I Love Kareem Hsssan Mahross Diap");
//        reveseString("Kareem");
//        addSpace("ILoveKareemHassanMahrossDiap");
        String name = "            Kareem";
        System.out.println(name);
        name = name.trim();
        System.out.println(name);
    }
    public static void countWords(String text){
       String [] words = text.split(" ");
       for (int i =0 ; i<words.length;i++){
           System.out.println(words[i]);
       }
    }
    public static void reveseString(String text){
         String newWord = "";
        for (int i=text.length()-1;i>=0;i--){
            newWord += text.charAt(i);
        }
        System.out.println(newWord);
    }
    public static void addSpace(String text){
        StringBuilder newWord = new StringBuilder(text);
        for(int i=1 ; i<newWord.length();i++){
            if(Character.isUpperCase(newWord.charAt(i))){
                newWord.insert(i,'_');
                i++;
            }
        }
        System.out.println(newWord);
    }
}
