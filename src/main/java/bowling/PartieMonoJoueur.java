package bowling;

/**
 * Cette classe a pour but d'enregistrer le nombre de quilles abattues lors des
 * lancers successifs d'<b>un seul et même</b> joueur, et de calculer le score
 * final de ce joueur
 */
public class PartieMonoJoueur {

    /**
     * Nombre de tours dans une partie
     */
    public static final int NOMBRE_DE_TOURS = 10;

    /**
     * Les tours de la partie, chacun relié au suivant
     */
    private final Tour[] tours = new Tour[NOMBRE_DE_TOURS];
    /**
     * Indice (de 0 à 9) du tour en cours
     */
    private int indiceTourCourant = 0;

    /**
     * Constructeur : crée les 10 tours, du dernier au premier, pour que chaque
     * tour connaisse son suivant.
     */
    public PartieMonoJoueur() {
        tours[NOMBRE_DE_TOURS - 1] = new DernierTour(NOMBRE_DE_TOURS);
        for (int i = NOMBRE_DE_TOURS - 2; i >= 0; i--) {
            tours[i] = new Tour(i + 1, tours[i + 1]);
        }
    }

    /**
     * Cette méthode doit être appelée à chaque lancer de boule
     *
     * @param nombreDeQuillesAbattues le nombre de quilles abattues lors de ce
     * lancer
     * @throws IllegalStateException si la partie est terminée
     * @return vrai si le joueur doit lancer à nouveau pour continuer son tour,
     * faux sinon
     */
    public boolean enregistreLancer(int nombreDeQuillesAbattues) {
        if (estTerminee()) {
            throw new IllegalStateException("La partie est terminée");
        }
        boolean leTourContinue = tourCourant().enregistreLancer(nombreDeQuillesAbattues);
        if (!leTourContinue) {
            indiceTourCourant++;
        }
        return leTourContinue;
    }

    /**
     * Cette méthode donne le score du joueur. Si la partie n'est pas terminée,
     * on considère que les lancers restants abattent 0 quille.
     *
     * @return Le score du joueur
     */
    public int score() {
        int total = 0;
        for (Tour tour : tours) {
            total += tour.score();
        }
        return total;
    }

    /**
     * @return vrai si la partie est terminée pour ce joueur, faux sinon
     */
    public boolean estTerminee() {
        return indiceTourCourant >= NOMBRE_DE_TOURS;
    }

    /**
     * @return Le numéro du tour courant [1..10], ou 0 si le jeu est fini
     */
    public int numeroTourCourant() {
        return estTerminee() ? 0 : tourCourant().getNumero();
    }

    /**
     * @return Le numéro du prochain lancer pour tour courant [1..3], ou 0 si le
     * jeu est fini
     */
    public int numeroProchainLancer() {
        return estTerminee() ? 0 : tourCourant().numeroProchainLancer();
    }

    private Tour tourCourant() {
        return tours[indiceTourCourant];
    }
}
