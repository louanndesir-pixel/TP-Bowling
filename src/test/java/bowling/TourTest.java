package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * Tests d'un tour normal et du calcul de ses bonus
 */
class TourTest {

	private Tour tour;
	private Tour suivant;

	@BeforeEach
	void setUp() {
		DernierTour dernier = new DernierTour(3);
		suivant = new Tour(2, dernier);
		tour = new Tour(1, suivant);
	}

	@Test
	void unStrikeTermineLeTour() {
		assertFalse(tour.enregistreLancer(10), "Strike : le tour est fini");
		assertTrue(tour.estUnStrike());
		assertFalse(tour.estUnSpare());
	}

	@Test
	void unSpareEstReconnu() {
		tour.enregistreLancer(2);
		tour.enregistreLancer(8);
		assertTrue(tour.estUnSpare());
		assertFalse(tour.estUnStrike());
	}

	@Test
	void unTourTermineRefuseUnLancer() {
		tour.enregistreLancer(1);
		tour.enregistreLancer(1);
		assertThrows(IllegalStateException.class, () -> tour.enregistreLancer(1));
	}

	@Test
	void nombreDeQuillesNegatifInterdit() {
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(-1));
	}

	@Test
	void plusDeDixQuillesInterdit() {
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(11));
	}

	@Test
	void plusDeDixQuillesSurLeTourInterdit() {
		tour.enregistreLancer(6);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(5),
				"Il ne reste que 4 quilles debout");
	}

	@Test
	void bonusDuSpareEstLePremierLancerSuivant() {
		tour.enregistreLancer(5);
		tour.enregistreLancer(5);
		suivant.enregistreLancer(7);
		suivant.enregistreLancer(1);
		assertEquals(10 + 7, tour.score());
	}

	@Test
	void bonusDuStrikeEstLesDeuxLancersSuivants() {
		tour.enregistreLancer(10);
		suivant.enregistreLancer(3);
		suivant.enregistreLancer(4);
		assertEquals(10 + 3 + 4, tour.score());
	}

	@Test
	void scoreSansBonusQuandLesLancersSuivantsNeSontPasJoues() {
		tour.enregistreLancer(10);
		assertEquals(10, tour.score(), "Les lancers à venir comptent pour 0");
	}
}