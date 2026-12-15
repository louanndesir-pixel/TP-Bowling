package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests du dernier tour (jusqu'à 3 lancers, quilles relevées après strike ou spare)
 */
class DernierTourTest {

	private DernierTour tour;

	@BeforeEach
	void setUp() {
		tour = new DernierTour(10);
	}

	@Test
	void sansStrikeNiSpareLeTourFaitDeuxLancers() {
		assertTrue(tour.enregistreLancer(3), "Après 1 lancer, le tour continue");
		assertFalse(tour.enregistreLancer(4), "Pas de spare : le tour est fini");
		assertTrue(tour.estTermine());
		assertEquals(7, tour.score());
	}

	@Test
	void unSpareDonneUneBouleSupplementaire() {
		tour.enregistreLancer(6);
		assertTrue(tour.enregistreLancer(4), "Spare : on a droit à une 3e boule");
		assertEquals(3, tour.numeroProchainLancer());
		assertFalse(tour.enregistreLancer(10), "Après 3 lancers, le tour est fini");
		assertEquals(20, tour.score());
	}

	@Test
	void unStrikeDonneDeuxBoulesSupplementaires() {
		assertTrue(tour.enregistreLancer(10), "Strike : le tour continue");
		assertTrue(tour.enregistreLancer(3));
		assertFalse(tour.enregistreLancer(7));
		assertEquals(20, tour.score());
	}

	@Test
	void troisStrikes() {
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		assertTrue(tour.estTermine());
		assertEquals(30, tour.score());
	}

	@Test
	void apresUnStrikePuisUnLancerPartielOnNePeutPasDepasserLesQuillesRestantes() {
		tour.enregistreLancer(10);
		tour.enregistreLancer(4);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(7),
				"Il ne reste que 6 quilles debout");
	}

	@Test
	void pasDeQuatriemeLancer() {
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		tour.enregistreLancer(10);
		assertThrows(IllegalStateException.class, () -> tour.enregistreLancer(0));
	}
}