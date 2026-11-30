public class CharacterHashing {
    public static void main(String[] args) {
        String str = "abcdabefc";
        int [] freq = new int[26];
        for (int i = 0; i < str.length(); i++) {
            freq[(str.charAt(i)) - 'a']++;
        }
        char ch = 'a';
        for (int i = 0; i < freq.length; i++) {
            System.out.println(ch++ + " frequency:"+ freq[i]);
        }
    }
}