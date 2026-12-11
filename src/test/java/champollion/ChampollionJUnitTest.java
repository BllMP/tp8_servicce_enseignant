package champollion;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

public class ChampollionJUnitTest {
	Enseignant untel;
	UE uml, java;
		
	@BeforeEach
	public void setUp() {
		untel = new Enseignant("untel", "untel@gmail.com");
		uml = new UE("UML");
		java = new UE("Programmation en java");		
	}
	

	@Test
	public void testNouvelEnseignantSansService() {
		assertEquals(0, untel.heuresPrevues(),
                        "Un nouvel enseignant doit avoir 0 heures prévues");
	}
	
	@Test
	public void testAjouteHeures() {
                // 10h TD pour UML
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml),
                        "L'enseignant doit maintenant avoir 10 heures prévues pour l'UE 'uml'");

		// 20h TD pour UML
        untel.ajouteEnseignement(uml, 0, 20, 0);
                
		assertEquals(10 + 20, untel.heuresPrevuesPourUE(uml),
                         "L'enseignant doit maintenant avoir 30 heures prévues pour l'UE 'uml'");		
		
	}
	
	@Test
	public void testHeuresPrevuesCM() {
		untel.ajouteEnseignement(uml, 10, 0, 0);

		assertEquals(15, untel.heuresPrevues(),
				"10h de CM doivent valoir 15h équivalent TD");
	}

	@Test
	public void testHeuresPrevuesTP() {
		untel.ajouteEnseignement(uml, 0, 0, 8);

		assertEquals(6, untel.heuresPrevues(),
				"8h de TP doivent valoir 6h équivalent TD");
	}

	@Test
	public void testHeuresPrevuesPourUEUnique() {
		untel.ajouteEnseignement(uml, 0, 10, 0);
		untel.ajouteEnseignement(java, 0, 20, 0);

		assertEquals(10, untel.heuresPrevuesPourUE(uml));
		assertEquals(20, untel.heuresPrevuesPourUE(java));
	}

	@Test
	public void testHeuresPrevuesPourUEInconnue() {
		untel.ajouteEnseignement(uml, 0, 10, 0);

		assertEquals(0, untel.heuresPrevuesPourUE(java),
				"Une UE sans enseignement prévu doit retourner 0");
	}

	@Test
	public void testEnSousService() {
		untel.ajouteEnseignement(uml, 0, 100, 0);

		assertTrue(untel.estEnSousService(),
				"100h prévues correspondent à un sous-service");
	}

	@Test
	public void testEstEnSousService() {
		untel.ajouteEnseignement(uml, 0, 100, 0);

		assertTrue(untel.estEnSousService());
	}	

	@Test
	public void testNEstPasEnSousService() {
		untel.ajouteEnseignement(uml, 0, 200, 0);

		assertFalse(untel.estEnSousService());
	}

	@Test
	public void testResteAPlanifierSansIntervention() {
		untel.ajouteEnseignement(uml, 10, 0, 0);

		assertEquals(10,
				untel.resteAPlanifier(uml, TypeIntervention.CM));
	}
}
