import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

/**
 * Implements the Boyer–Moore pattern-search algorithm and provides test/measurement methods
 * (operation counter) to analyze its behavior and performance
 */
class BoyerMooreAlgo {
    /**
     * Operation counter used to measure efficiency
     */
    long cpt;

    /**
     * Program entry point
     */
    void principal() {
        testBoyerMooreAlgo();
        testBoyerMooreAlgoEfficacite();
        testConstruireTableauSauts();
        testConstruireTableauSuffixes();
    }

    /**
     * Constructor for the BoyerMooreAlgo class
     */
    BoyerMooreAlgo(){
    }

    /**
     * Searches for all occurrences of the pattern in the text using the Boyer–Moore algorithm,
     * combining the "bad character" shift (jump table) and the "good suffix" shift (suffix table)
     *
     * @param text The text (list of characters) in which to perform the search
     * @param pattern The pattern (string) to search for in the text
     * @return The list of positions (1-based indices) where the pattern is found in the text
     */
    ArrayList<Integer> boyerMooreAlgo(ArrayList<Character> text, String pattern) {
        ArrayList<Integer> indices = new ArrayList<>();
        int n = text.size();
        int m = pattern.length();

        if (m != 0 && n >= m) {
            int s = 0;
            while (s <= (n - m)) {
                int[] d2Table = construireTableauSuffixes(pattern);
                int j = m - 1;

                while (j >= 0) {
                    cpt++;
                    if (pattern.charAt(j) == text.get(s + j)) {
                        j--;
                    } else {
                        break;
                    }
                }

                if (j < 0) {
                    indices.add(s + 1);
                    s += d2Table[0];
                } else {
                    int[] d1Table = construireTableauSauts(pattern, j);
                    char badChar = text.get(s + j);
                    int badIndex = (int) badChar;

                    int d1;
                    if (badIndex >= 0 && badIndex < 256) {
                        d1 = d1Table[badIndex];
                    } else {
                        d1 = j + 1;
                    }

                    int d2 = d2Table[j + 1];
                    s += Math.max(d1, d2);
                }
            }
        }
        return indices;
    }

    /**
     * Jump table (bad character rule): for each ASCII character, indicates how far to shift the pattern
     * after a mismatch at index j (j+1 if the character does not appear before j; otherwise, the distance
     * to its last occurrence before j)
     *
     * @param pattern The pattern used to build the table
     * @param j The index in the pattern where the comparison fails
     * @return An integer array of size 256 giving, for each ASCII character, the shift to apply
     */
    int[] construireTableauSauts(String pattern, int j) {
        int k = j + 1;
        int[] ASCII = new int[256];
        Arrays.fill(ASCII, k);

        for (int i = j - 1; i >= 0; i--) {
            int code = (int) pattern.charAt(i);
            if (code >= 0 && code < 256) {
                if (ASCII[code] == k) {
                    ASCII[code] = j - i;
                }
            }
        }
        return ASCII;
    }

    /**
     * Suffix table (good suffix rule): for each position in the pattern, indicates how far to shift the pattern
     * when a suffix of the pattern has been matched, so that the next possible occurrence of this suffix is aligned
     * (or the longest compatible prefix if no internal occurrence exists)
     *
     * @param pattern The pattern (string) used to build the table
     * @return An integer array of size pattern.length() + 1 giving, for each position, the "good suffix" shift
     */
    int[] construireTableauSuffixes(String pattern) {
        int m = pattern.length();
        int[] suffixes = new int[m + 1];
        int[] f = new int[m + 1];

        Arrays.fill(suffixes, m);

        int i = m;
        int j = m + 1;
        f[i] = j;
        while (i > 0) {
            while (j <= m && pattern.charAt(i - 1) != pattern.charAt(j - 1)) {
                if (suffixes[j] == m) {
                    suffixes[j] = j - i;
                }
                j = f[j];
            }
            i--;
            j--;
            f[i] = j;
        }

        j = f[0];
        for (i = 0; i <= m; i++) {
            if (suffixes[i] == m) {
                suffixes[i] = j;
            }
            if (i == j) {
                j = f[j];
            }
        }
        return suffixes;
    }

    /**
     * Tests the boyerMooreAlgo method
     */
    void testBoyerMooreAlgo() {
        System.out.println("Test de la méthode boyerMooreAlgo()");
        testCasBoyerMooreAlgo(new ArrayList<Character>(Arrays.asList('b','a','a','b','a','m','n','o','a','b','a','p','q','r','a','b','a','s','t','u','a','b','a')), "aba", new ArrayList<Integer>(Arrays.asList(3, 9, 15, 21)));
        testCasBoyerMooreAlgo(new ArrayList<Character>(Arrays.asList('a','b','a','b','a','b','a')), "aba", new ArrayList<Integer>(Arrays.asList(1, 3, 5)));
    }

    /**
     * Tests one call to the boyerMooreAlgo method
     *
     * @param text The text to test
     * @param pattern The pattern to test
     * @param result Expected result
     */
    void testCasBoyerMooreAlgo(ArrayList<Character> text, String pattern, ArrayList<Integer> result) {
        ArrayList<Integer> tab = boyerMooreAlgo(text, pattern);
        if (tab.equals(result)) {
            System.out.println("\t Test OK");
        } else {
            System.out.println("\t Echec du test : attendu " + result + " mais reçu " + tab);
        }
    }
    /**
     * Tests the efficiency of the Boyer–Moore algorithm
     */
    void testBoyerMooreAlgoEfficacite() {

        //Efficaicte texte aleatoire
        System.out.println("Test efficienty random text");
        ArrayList<Character> tab1 = new ArrayList<>();
        int n1 = 100000;
        Random rand = new Random();

        for (int i = 0; i < 7; i++) {
            tab1.clear();
            for (int y = 0; y < n1; y++) {
                tab1.add((char) ('a' + rand.nextInt(26)));
            }
            
            cpt = 0;
            
            long timeStart = System.currentTimeMillis();
            boyerMooreAlgo(tab1, "aa");
            long timeDiff = System.currentTimeMillis()-timeStart;
            double complexite = (double) tab1.size();
            
            System.out.print("\t Nombre de case :  " + tab1.size() + "\t \t");
            System.out.print("Time : " + timeDiff + "\t \t");
            System.out.print("Cpt = " + cpt + "\t \t");
            System.out.println("cpt / O(n) = " + ((double) cpt / complexite));
            n1 = n1*2;
        }

        //Efficaicte texte sans la chaine
        System.out.println("Test efficienty not chaine in text");
        ArrayList<Character> tab2 = new ArrayList<>();
        int n2 = 100000;

        for (int i = 0; i < 7; i++) {
            tab2.clear();
            for (int y = 0; y < n2; y++) {
                tab2.add('a');
            }
            
            cpt = 0;
            
            long timeStart = System.currentTimeMillis();
            boyerMooreAlgo(tab2, "a");
            long timeDiff = System.currentTimeMillis()-timeStart;
            double complexite = (double) tab2.size();
            
            System.out.print("\t Nombre de case :  " + tab2.size() + "\t \t");
            System.out.print("Time : " + timeDiff + "\t \t");
            System.out.print("Cpt = " + cpt + "\t \t");
            System.out.println("cpt / O(n) = " + ((double) cpt / complexite));
            
			n2 = n2*2;
        }

        //Efficaicte texte que la chaine dedans
        System.out.println("Test efficienty just chiane in text");
        ArrayList<Character> tab3 = new ArrayList<>();
        int n3 = 100000;

        for (int i = 0; i <7; i++) {
            tab3.clear();
            while (tab3.size() < n3) {
                tab3.add((char)(int)(Math.random()*26));
            }
            cpt = 0;
            long timeStart = System.currentTimeMillis();
            boyerMooreAlgo(tab3, "aaa");
            long timeDiff = System.currentTimeMillis()-timeStart;
            double complexite = (double) tab3.size();
			
			System.out.print("\t Nombre de case :  " + tab3.size() + "\t \t");
            System.out.print("Time : " + timeDiff + "\t \t");
            System.out.print("Cpt = " + cpt + "\t \t");
            System.out.println("cpt / O(n) = " + ((double) cpt / complexite));
			
            n3 =n3*2;
        }
    }

    /**
    * Tests the construireTableauSauts method
    */
    void testConstruireTableauSauts(){
        System.out.println("Test methode construireTableauSauts()");
        System.out.println();
        
        System.out.println("Cas normaux :");
        int[] test1 = new int[256];
        Arrays.fill(test1, 3);
        test1[(int)'a'] = 2;
        test1[(int)'b'] = 1;
        testCasConstruireTableauSauts("aba", 2, test1);
        
        int[] test2 = new int[256];
        Arrays.fill(test2, 6);
        test2[(int)'a'] = 2;
        test2[(int)'b'] = 4;
        test2[(int)'r'] = 3;
        test2[(int)'c'] = 1;
        testCasConstruireTableauSauts("abracadabra", 5, test2);
        System.out.println();
        
        System.out.println("Cas limites :");
        int[] test3 = new int[256];
        Arrays.fill(test3, 1);
        testCasConstruireTableauSauts("a", 0, test3);
        
        int[] test4 = new int[256];
        Arrays.fill(test4, 2);
        test4[(int)'a'] = 1;
        testCasConstruireTableauSauts("ab", 1, test4);
        System.out.println();
    }

    /**
     * Tests one call to the construireTableauSauts method
     *
     * @param pattern The pattern to process
     * @param j Index j
     * @param result Expected result (ASCII array of 256 elements)
     */
    void testCasConstruireTableauSauts(String pattern, int j, int[] result){
        int[] ret;
        
        ret = construireTableauSauts(pattern, j);
        
        if (Arrays.equals(ret, result)){
            System.out.println("Test OK");
        }
        else{
            System.out.println("Erreur du test");
        }
    }

    /**
     * Tests the construireTableauSuffixes method
     */
    void testConstruireTableauSuffixes(){
        System.out.println("Test methode construireTableauSuffixes()");
        System.out.println();
        
        System.out.println("Cas normaux :");
        testCasConstruireTableauSuffixes("aba", new int[]{2, 2, 2, 1});
        testCasConstruireTableauSuffixes("ab", new int[]{2, 2, 1});
        testCasConstruireTableauSuffixes("a", new int[]{1, 1});
        System.out.println();
        
        System.out.println("Cas limites :");
        testCasConstruireTableauSuffixes("aa", new int[]{1, 1, 2});
        testCasConstruireTableauSuffixes("aaa", new int[]{1, 1, 2, 3});
        System.out.println();
    }

    /**
     * Tests one call to the construireTableauSuffixes method
     *
     * @param pattern The pattern to process
     * @param result Expected result
     */
    void testCasConstruireTableauSuffixes(String pattern, int[] result){
        int[] ret;
        
        ret = construireTableauSuffixes(pattern);
        
        if (Arrays.equals(ret, result)){
            System.out.println("Test OK");
        }
        else{
            System.out.println("Erreur du test");
        }
    }
}
