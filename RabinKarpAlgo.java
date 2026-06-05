import java.util.ArrayList;
import java.util.Arrays;

/**
 * Implements the Rabin–Karp pattern-search algorithm and provides test/measurement methods
 */
class RabinKarpAlgo{
    /**
     * Operation counter used to measure efficiency
     */
    long cpt;

	/**
	 * Program entry point
	 */
	void principal(){
		testRabinKarpAlgo();
        testRabinKarpAlgoEfficiency();
	}

    /**
     * Rabin–Karp algorithm.
     *
     * @param text The text in which to search for the pattern
     * @param pattern The pattern to search for in the text
     * @return A list of indices where the pattern was found in the text
     */
    ArrayList<Integer> rabinKarpAlgo ( ArrayList<Character> text, String pattern){
        ArrayList<Integer> tab = new ArrayList<>();
        int base = 101;
        int hashText = 0;
        int hashPattern = 0;
        if (text.size() >= pattern.length() && pattern.length()>0){

            // calcul le hash du pattern
            for (int i =0;i<pattern.length();i++){
                hashPattern += (int) (pattern.charAt(i) * Math.pow(base, pattern.length() - i -1));
            }

            // calcul le hash du premier pattern dans le texte
            for (int i=0;i<pattern.length();i++){
                hashText += (int) (text.get(i) * Math.pow(base, pattern.length()- i -1));
            }

            int i = 0;
            do{
                if (hashText==hashPattern){

                    //verification de tous caracteres
                    int y = 0;
                    boolean value = true;
                    while(y<pattern.length() && value==true){
                        if ( (int) text.get(y+i) != (int) pattern.charAt(y)){
                            value=false;
                        }
                        y++;
                    }

                    if (value==true){
                        tab.add(i+1);
                    }

                }

                // calcul du hash suivant
                if (i < text.size() - pattern.length()){
                    hashText = ( (int) (hashText - ( (int) text.get(i)*Math.pow(base,pattern.length()-1)))*base + (int) text.get(i+pattern.length())) ;
                }
                i++;
                cpt++;

            }while(i<=text.size()-pattern.length());
        }
        return tab;
    }


	/**
	 * Teste la méthode rabinKarpAlgo()
	 */
	void testRabinKarpAlgo(){
        System.out.println("Test de la méthode rabinKarpAlgo()");
        System.out.println();

        System.out.println("Test cas normaux : ");
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList('b','a','a','b','a','m','n','o','a','b','a','p','q','r','a','b','a','s','t','u','a','b','a')), "aba", new ArrayList<Integer>(Arrays.asList(3,9,15,21)));
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList('b','a','a','b','a','m','n','o','a','b','a','p','q','r','a','b','a','s','t','u','a','b')), "aba", new ArrayList<Integer>(Arrays.asList(3,9,15)));
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList('b','a','z','b','a','m','n','o','z','b','z','p','q','r','a','b','a','s','t','u','a','b')), "aba", new ArrayList<Integer>(Arrays.asList(15)));
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList('a','b','a','b','b','b','a')), "aba", new ArrayList<Integer>(Arrays.asList(1)));
        System.out.println();

        System.out.println("Test cas limites :");
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList('a','b','a','b','a','b','a')), "aba", new ArrayList<Integer>(Arrays.asList(1,3,5)));
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList()), "aba", new ArrayList<Integer>(Arrays.asList()));
        testCasRabinKarpAlgo(new ArrayList<Character>(Arrays.asList()), "", new ArrayList<Integer>(Arrays.asList()));
        System.out.println();
	}

	/**
     * Tests one call to the rabinKarpAlgo() method
     *
     * @param text The text to test
     * @param pattern The pattern to test
     * @param result Expected result
     */
	void testCasRabinKarpAlgo(ArrayList<Character> text, String pattern, ArrayList<Integer> result){
        ArrayList<Integer> tab;

        tab = rabinKarpAlgo(text, pattern);

        if ( tab.equals(result)){
            System.out.println("\t Test OK");
        }
        else{
            System.out.println("\t Echec du test");
        }
	}

	/**
	 * Tests the algorithmic efficiency of the rabinKarpAlgo method
	 */
	void testRabinKarpAlgoEfficiency(){
        //local variables
        ArrayList<Character> tab =new ArrayList<>();
        String pattern;
        double timeStart, timeEnd, timeDiff;
        int n = 100000;



        //test pire cas, 
        System.out.println("Test worst case");
        for (int i = 0; i<7; i++){

            tab.clear();
            for (int y = 0; y<n; y++){
                tab.add('a');
            }

            int m = 2;
            char[] p = new char[m];
            for (int k = 0; k<m-1; k++){
                p[k] = 'a';
            }
            p[m-1] = 'a';
            pattern = new String(p);

            cpt=0;
            
            timeStart=System.currentTimeMillis();
            rabinKarpAlgo(tab, pattern);
            timeEnd=System.currentTimeMillis();

            double complexity = (long) tab.size() + (long) pattern.length();

			timeDiff = timeEnd - timeStart;
            System.out.print("\t Nombre de case :  " + tab.size() + "\t \t");
            System.out.print("Taille du pattern : " + pattern.length() + "\t \t");
            System.out.print("Time : " + timeDiff + "\t \t");
            System.out.print("Cpt = " + cpt + "\t \t");
            System.out.println("cpt /(n+m) = " + cpt / complexity);

            n=n*2;
        }
        System.out.println();


        n = 100000;


        //test random cas : O(n+m)
        System.out.println("Test random case");
        for (int i = 0; i<7; i++){

            tab.clear();
            for (int y=0; y<n ; y++){
                tab.add((char)(int)(Math.random()*26));
            }

            pattern = "aa";
            cpt = 0;
            
            timeStart=System.currentTimeMillis();
            rabinKarpAlgo(tab, pattern);
            timeEnd=System.currentTimeMillis();
            timeDiff = timeEnd-timeStart;

            long complexity = tab.size() + pattern.length();


            System.out.print("\t Number of case :  " + tab.size() + "\t \t");
            System.out.print("Time : " + timeDiff + "\t \t");
            System.out.print("Cpt = " + cpt + "\t \t");
            System.out.println("cpt / O(n+m) = " + ((double) cpt / (double) complexity));

            n=n*2;
        }
    }
}
