public class Main {
    public static void main(String[] args) {

        KMP kmp = new KMP();

        // 1) Short string
        String text1 = "ABABAB";
        String pat1 = "ABAB";
        System.out.println("=== SHORT TEST ===");
        kmp.search(pat1, text1);

        // 2) Medium-length string
        String text2 = "AABACAABABABDABACABAB"; //"AABACA|ABABAB|DABAC|ABAB|"
        String pat2 = "ABAB";
        System.out.println("=== MEDIUM TEST ===");
        kmp.search(pat2, text2);


        // 3) Long string
        String text3 = "ABABCABABGABABMABABPOPBABABABCABABABMMABABABABABABABABCABABABABCABABNAGDGDKAJABABDHHDCABABBEBABPOPUPCABAT";
        //ABAB|C|ABAB|G|ABAB|M|ABAB|POPB|ABABAB|C|ABAB|ABMM|ABABABABABABABAB|C|ABAB|ABAB|C|ABAB|NAGDGDKAJ|ABAB|DHHDC|ABAB|BEBABPOPUPCABAT
        String pat3 = "ABAB";
        System.out.println("=== LONG TEST ===");
        kmp.search(pat3, text3);
    }
}
