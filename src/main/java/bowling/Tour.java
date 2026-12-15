package bowling;

import java.util.ArrayList;
import java.util.List;

/**
 * Un tour "normal" (tours 1 à 9) d'une partie de bowling.
 * Un tour comporte 1 lancer (strike) ou 2 lancers.
 * Chaque tour connaît le tour suivant, ce qui lui permet de calculer
 * le bonus apporté par un spare ou un strike.
 */
public class Tour {

	/** Nombre de quilles en début de tour */
	public static final int NOMBRE_DE_QUILLES = 10;

	private final int numero;
	private final Tour suivant;
	/** Les quilles abattues à chaque lancer de ce tour */
	protected final List<Integer> lancers = new ArrayList<>();

	/**
	 * @param numero  le numéro de ce tour [1..10]
	 * @param suivant le tour suivant (null pour le dernier tour)
	 */
	public Tour(int numero, Tour suivant) {
		this.numero = numero;
		this.suivant = suivant;
	}

	public int getNumero() {
		return numero;
	}

	/**
	 * Enregistre un lancer dans ce tour
	 *
	 * @param nombreDeQuillesAbattues le nombre de quilles abattues
	 * @return vrai si le tour continue (il faut lancer à nouveau), faux sinon
	 * @throws IllegalStateException    si le tour est déjà terminé
	 * @throws IllegalArgumentException si le nombre de quilles est impossible
	 */
	public boolean enregistreLancer(int nombreDeQuillesAbattues) {
		if (estTermine()) {
			throw new IllegalStateException("Le tour n°" + numero + " est terminé");
		}
		if (nombreDeQuillesAbattues < 0 || nombreDeQuillesAbattues > quillesDebout()) {
			throw new IllegalArgumentException(
					"Nombre de quilles invalide : " + nombreDeQuillesAbattues
					+ " (il reste " + quillesDebout() + " quilles debout)");
		}
		lancers.add(nombreDeQuillesAbattues);
		return !estTermine();
	}

	/**
	 * @return le nombre de quilles encore debout avant le prochain lancer
	 */
	protected int quillesDebout() {
		return NOMBRE_DE_QUILLES - quillesAbattues();
	}

	/**
	 * @return vrai si le tour est fini (strike, ou 2 lancers effectués)
	 */
	public boolean estTermine() {
		return estUnStrike() || lancers.size() == 2;
	}

	/**
	 * @return vrai si les 10 quilles ont été abattues au premier lancer
	 */
	public boolean estUnStrike() {
		return premierLancer() == NOMBRE_DE_QUILLES;
	}

	/**
	 * @return vrai si les 10 quilles ont été abattues en 2 lancers
	 */
	public boolean estUnSpare() {
		return !estUnStrike() && lancers.size() >= 2
				&& lancer(0) + lancer(1) == NOMBRE_DE_QUILLES;
	}

	/**
	 * @return le numéro du prochain lancer dans ce tour
	 */
	public int numeroProchainLancer() {
		return lancers.size() + 1;
	}

	/**
	 * @return le total des quilles abattues dans ce tour (sans bonus)
	 */
	public int quillesAbattues() {
		int total = 0;
		for (int quilles : lancers) {
			total += quilles;
		}
		return total;
	}

	/**
	 * Calcule les points rapportés par ce tour, bonus compris.
	 * Les lancers pas encore joués comptent pour 0.
	 *
	 * @return les points du tour
	 */
	public int score() {
		int points = quillesAbattues();
		if (estUnStrike()) {
			points += suivant.deuxPremiersLancers();
		} else if (estUnSpare()) {
			points += suivant.premierLancer();
		}
		return points;
	}

	/**
	 * @return les quilles abattues au premier lancer de ce tour (0 si pas joué)
	 */
	protected int premierLancer() {
		return lancer(0);
	}

	/**
	 * Les quilles abattues par les deux lancers qui suivent le début de ce tour.
	 * Si ce tour est un strike, le deuxième lancer est pris dans le tour suivant.
	 *
	 * @return la somme des deux premiers lancers à partir de ce tour
	 */
	protected int deuxPremiersLancers() {
		if (estUnStrike()) {
			return NOMBRE_DE_QUILLES + suivant.premierLancer();
		}
		return lancer(0) + lancer(1);
	}

	/**
	 * @param index l'indice du lancer dans ce tour
	 * @return les quilles abattues à ce lancer, ou 0 s'il n'a pas encore eu lieu
	 */
	protected int lancer(int index) {
		return index < lancers.size() ? lancers.get(index) : 0;
	}
}