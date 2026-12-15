package bowling;

/**
 * Le dernier tour (n°10) d'une partie de bowling.
 * Il peut comporter jusqu'à 3 lancers : en cas de spare le joueur a droit
 * à une boule supplémentaire, en cas de strike à deux boules supplémentaires.
 * Les points du dernier tour sont simplement la somme de ses lancers.
 */
public class DernierTour extends Tour {

	/** Nombre maximum de lancers au dernier tour */
	public static final int LANCERS_MAX = 3;

	/**
	 * @param numero le numéro de ce tour (normalement 10)
	 */
	public DernierTour(int numero) {
		super(numero, null);
	}

	/**
	 * Le tour est fini après 3 lancers, ou après 2 lancers
	 * si le joueur n'a fait ni strike ni spare.
	 */
	@Override
	public boolean estTermine() {
		if (lancers.size() == LANCERS_MAX) {
			return true;
		}
		return lancers.size() == 2 && lancer(0) + lancer(1) < NOMBRE_DE_QUILLES;
	}

	/**
	 * Au dernier tour, les quilles sont relevées après un strike ou un spare.
	 */
	@Override
	protected int quillesDebout() {
		switch (lancers.size()) {
			case 0:
				return NOMBRE_DE_QUILLES;
			case 1:
				// après un strike, on relève les quilles
				return estUnStrike() ? NOMBRE_DE_QUILLES : NOMBRE_DE_QUILLES - lancer(0);
			default:
				if (estUnStrike() && lancer(1) < NOMBRE_DE_QUILLES) {
					// strike puis lancer partiel : il reste les quilles non abattues
					return NOMBRE_DE_QUILLES - lancer(1);
				}
				// strike puis strike, ou spare : on relève les quilles
				return NOMBRE_DE_QUILLES;
		}
	}

	/**
	 * Pas de bonus au dernier tour : les lancers supplémentaires
	 * sont déjà comptés dans la somme des quilles abattues.
	 */
	@Override
	public int score() {
		return quillesAbattues();
	}

	/**
	 * Au dernier tour, les deux premiers lancers sont dans ce même tour.
	 */
	@Override
	protected int deuxPremiersLancers() {
		return lancer(0) + lancer(1);
	}
}