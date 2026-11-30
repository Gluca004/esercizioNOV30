package nov30;

public class ContoTest {

	public static void main(String[] args) {
		Conto primoConto;
		primoConto = new Conto();
		
		primoConto.ContoIniziale = 1000.00;
		primoConto.Versamento = 350.00;
		primoConto.Prelievo = 700.00;
		
		primoConto.InizializzaConto();
		primoConto.EffettuaVersamento();
		primoConto.Conto1Versamento();
		primoConto.EffettuaPrelievo();
		primoConto.EffettuaInteresse();
		primoConto.Conto1Prelievo();

		
		Conto secondoConto;
		secondoConto = new Conto();
		
		secondoConto.ContoIniziale = 2400.00;
		secondoConto.Prelievo = 1200.00;
		secondoConto.Versamento = 200.00;
		
		secondoConto.InizializzaConto();
		secondoConto.EffettuaPrelievo();
		secondoConto.Conto2Prelievo();
		secondoConto.EffettuaVersamento();
		secondoConto.EffettuaInteresse();
		secondoConto.Conto2Versamento();
	}

}
