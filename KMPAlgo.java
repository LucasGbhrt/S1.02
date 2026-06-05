/**
* S1.02
* KMPAlgo
* @author GUEBHART Lucas
**/
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Random;

class KMPAlgo{
	
	long cpt;
	
	void principal(){
		testKMPAlgo();
		testKMPAlgoEfficiency();
		testKMPAlgoEfficiencyRandom();
	}
	
	
	
	/**
	* Implements the Knuth–Morris–Pratt (KMP) pattern‑matching algorithm.
	* 
	* KMP searches for all occurrences of a pattern within a text by avoiding
	* unnecessary comparisons. It relies on a prefix function that determines 
	* how far the pattern can be shifted when a mismatch occurs.
	* Returns the list of positions where the pattern occurs.
	*
	* @param text - the text in which the pattern is searched
	* @param pattern - the character sequence to search for
	* @return the list of positions where the pattern appears in the text
	*/
	ArrayList<Integer> kmpAlgo(ArrayList<Character> text, String pattern) {
		ArrayList<Integer> position = new ArrayList<>();
		int t = text.size();
		int p = pattern.length();
		//Prefix search
		int[] prefix = new int[p];
		int j = 0;
		for(int i = 1; i < p; i++){
			while(j > 0 && pattern.charAt(i) != pattern.charAt(j)){
				j = prefix[j - 1];
			}
			cpt++;
			if(pattern.charAt(i) == pattern.charAt(j)){
				j++;
			}
			prefix[i] = j;
		}
		//Pattern search in the text
		j = 0;
		for(int i = 0; i < t; i++){
			while(j > 0 && text.get(i) != pattern.charAt(j)){
				j = prefix[j - 1];
			}
			cpt++;
			if(text.get(i) == pattern.charAt(j)){
				j++;
			}
			if(j == p){
				position.add(i - p + 1 + 1);
				j = prefix[j - 1];
			}
		}
		return position;
	}
	
	
	
	
	
	/**
	* Tests the kmpAlgo() method.
	*/
	void testKMPAlgo(){
		System.out.println ();
		System.out.println ("*** testKMPAlgo() ***");
		
		System.out.println ("** Cas Normaux");
		
		ArrayList<Character> text0 = new ArrayList<> (Arrays.asList ('a'));
		System.out.println("Chaine de texte : "+text0);
		ArrayList<Integer> position0 = new ArrayList<> (Arrays.asList (1));
		String motif = "a";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position0);
		testCasKMPAlgo(text0,motif,position0);
		
		ArrayList<Character> text1 = new ArrayList<> (Arrays.asList ('a'));
		System.out.println("Chaine de texte : "+text1);
		ArrayList<Integer> position1 = new ArrayList<>();
		motif = "b";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position1);
		testCasKMPAlgo(text1,motif,position1);
		
		ArrayList<Character> text2 = new ArrayList<> (Arrays.asList ('b','a','c','b','b','a','b'));
		System.out.println("Chaine de texte : "+text2);
		ArrayList<Integer> position2 = new ArrayList<> (Arrays.asList (1,4,5,7));
		motif = "b";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position2);
		testCasKMPAlgo(text2,motif,position2);
		
		ArrayList<Character> text3 = new ArrayList<> (Arrays.asList ('a','a','a','b','a','a','b'));
		System.out.println("Chaine de texte : "+text3);
		ArrayList<Integer> position3 = new ArrayList<> (Arrays.asList (1,2,5));
		motif = "aa";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position3);
		testCasKMPAlgo(text3,motif,position3);
		
		System.out.println ("** Cas Limites");
		
		ArrayList<Character> text4 = new ArrayList<>();
		System.out.println("Chaine de texte : "+text4);
		ArrayList<Integer> position4 = new ArrayList<>();
		motif = "a";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position4);
		testCasKMPAlgo(text4,"a",position4);
		
		ArrayList<Character> text5 = new ArrayList<>();
		System.out.println("Chaine de texte : "+text5);
		ArrayList<Integer> position5 = new ArrayList<>();
		motif = "";
		System.out.println("Motif rechercher = "+motif);
		System.out.println("Liste position motif = "+position5);
		testCasKMPAlgo(text5,"",position5);
	}
	
	
	/**
	* Tests a call to the kmpAlgo method.
	*
	* @param text - the text in which the pattern is searched
	* @param pattern - the character sequence to search for
	* @param result - the expected result
	*/
	void testCasKMPAlgo(ArrayList<Character> text, String pattern, ArrayList<Integer> result){
		ArrayList<Integer> resultat = kmpAlgo(text, pattern);
		if (resultat.equals(result)){
			System.out.println ("- Test OK -");
		} 
		else {
			System.out.println ("- ERREUR Test -");
		}
	}
	
	
	
	
	
	
	
	/**
	* Searches for a pattern within an array.
	* Measures the efficiency of the method.
	*/
	void testKMPAlgoEfficiency(){
		System.out.println ("*** testKMPAlgoEfficiency() ***");
		ArrayList<Character> text;
		long t1, t2, diffT;
		int n = 100000;
		String pattern = "aa";
		double m = pattern.length();
		for (int i = 1; i <= 7; i++ ) {
			text = new ArrayList<>(n);
			for(int j = 0; j<n; j++){
				text.add('a');
			}
			System.out.println ( "Nbre de valeurs = " + n );
			cpt = 0;
			t1 = System.currentTimeMillis();
			kmpAlgo( text, pattern );
			t2 = System.currentTimeMillis();
			diffT = t2-t1;
			System.out.println ( "Tps = " + diffT + " ms" );
			System.out.println ( "cpt / n + m = " +
			(double)cpt/(n+m) + " constant = 1" );
			n = n * 2;
		}
		System.out.println();	
	}





	/**
	* Searches for a pattern in a randomly filled array.
	* Measures the efficiency of the method.
	*/
	void testKMPAlgoEfficiencyRandom(){
		System.out.println ("*** testKMPAlgoEfficiencyRandom() ***");
		Random hasard = new Random();
		ArrayList<Character> text;
		long t1, t2, diffT;
		int n = 100000;
		String pattern = "aa";
		double m = pattern.length();
		for (int i = 1; i <= 7; i++ ) {
			text = new ArrayList<>(n);
			for(int j = 0; j<n; j++){
				char lettre = (char) ('a' + hasard.nextInt(26));
				text.add(lettre);
			}
			System.out.println ( "Nbre de valeurs = " + n );
			cpt = 0;
			t1 = System.currentTimeMillis();
			kmpAlgo( text, pattern );
			t2 = System.currentTimeMillis();
			diffT = t2-t1;
			System.out.println ( "Tps = " + diffT + " ms" );
			System.out.println ( "cpt / n + m = " +
			(double)cpt/(n+m) + " constant = 1" );
			n = n * 2;
		}
		System.out.println();	
	}
}

