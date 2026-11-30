package nov30;

public class ContoTest {

	public static void main(String[] args) {
		Conto primoConto;
		primoConto = new Conto();
		
		primoConto.ContoIniziale = 1000.00;
		primoConto.Versamento = 350.00;
		primoConto.ContoAggiornato1 = primoConto.ContoIniziale + primoConto.Versamento;
		primoConto.Prelievo = 700.00;
		primoConto.ContoAggiornato2 = primoConto.ContoAggiornato1 - primoConto.Prelievo;
		primoConto.Interesse = primoConto.ContoAggiornato2 + ((primoConto.ContoAggiornato2 / 100) * 3);
		primoConto.Conto1();
		
		Conto secondoConto;
		secondoConto = new Conto();
		secondoConto.ContoIniziale = 2400.00;
		secondoConto.Prelievo = 1200.00;
		secondoConto.ContoAggiornato1 = secondoConto.ContoIniziale - secondoConto.Prelievo;
		secondoConto.Versamento = 200.00;
		secondoConto.ContoAggiornato2 = secondoConto.ContoAggiornato1 + secondoConto.Versamento;
		secondoConto.Interesse = secondoConto.ContoAggiornato2 + ((secondoConto.ContoAggiornato2 / 100) * 3);
		secondoConto.Conto2();
		

	}

}
