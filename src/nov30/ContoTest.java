package nov30;

public class ContoTest {

	public static void main(String[] args) {
		Conto primoConto;
		primoConto = new Conto();
		
		primoConto.ContoIniziale = 1000.00;
		primoConto.InizializzaConto();
		primoConto.Versamento = 350.00;
		primoConto.EffettuaVersamento();
		primoConto.Prelievo = 700.00;
		primoConto.EffettuaPrelievo();
		primoConto.EffettuaInteresse();
		
		Conto secondoConto;
		secondoConto = new Conto();
		
		secondoConto.ContoIniziale = 2400.00;
		secondoConto.InizializzaConto();
		secondoConto.Prelievo = 1200.00;
		secondoConto.EffettuaPrelievo();
		secondoConto.Versamento = 200.00;
		secondoConto.EffettuaVersamento();
		secondoConto.EffettuaInteresse();

	}

}
