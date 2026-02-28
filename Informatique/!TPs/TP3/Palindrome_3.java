
public class Palindrome_3 {
    public static void main(String[] args) {
        
        String S;
        int i=0;
        
        System.out.print("donnez le mot : ");
        S = Lire.S();
        
        int longueur = S.length();

        while((i < longueur/2) && S.charAt(i) == S.charAt(longueur-1-i)){

            System.out.println(i + "->" + S.charAt(i) + "-" + S.charAt(longueur-i-1));
            i++;
        }

        if(S.charAt(i) != S.charAt(longueur-i-1)){
			System.out.println("pas palindrome");
        }
        else{
        System.out.println("palindrome");
        }        
    }
}
