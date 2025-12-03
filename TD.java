package fr.thomas.snippets;

import java.util.Random;
import java.util.Scanner;

/**
 * Fonctions java que j'aime utiliser
 */
public class TD {
	static Scanner sc = new Scanner(System.in);

	/**
	 * @param min
	 * @param max
	 * @return Un entier aléatoire entre le maximum inclu et le minimum inclu
	 */
	public static int alea(int min, int max) {
		Random r = new Random();
		if (max < min) {
	        throw new IllegalArgumentException("max < min impossible");
		}
		int range = max - min + 1;
		int result = r.nextInt(range) + min;
		return (int) result;
	}
	
	/**
	 * fait un print avec un nom différent
	 * @param objet l'objet à afficher
	 */
	public static void affiche(Object objet) {
		System.out.print(objet + " ");
	}

	/**
	 * @param affiche le texte à l'utilisateur au moment de la saisie
	 * @return le String entré par l'utilisateur
	 */
	public static String saisieString(String affiche) {
		System.out.println(affiche);
		String result = sc.nextLine();
		sc.close();
		return result;
	}

	/**
	 * @param affiche le texte à l'utilisateur au moment de la saisie
	 * @return le int entré par l'utilisateur
	 */
	public static int saisieInt(String affiche) {
		System.out.println(affiche);
		int result = sc.nextInt();
		sc.close();
		return result;
	}

	/**
	 * @param affiche le texte à l'utilisateur au moment de la saisie
	 * @return le char entré par l'utilisateur
	 */
	public static char saisieChar(String affiche) {
		System.out.println(affiche);
		char result = sc.next().charAt(0);
		sc.close();
		return result;
	}
	
}
