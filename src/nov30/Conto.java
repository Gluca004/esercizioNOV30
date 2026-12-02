package nov30;

public class Conto {
	public double ContoIniziale;
	public double Versamento;
	public double Interesse;
	public double Prelievo;
	public double ContoAggiornato;
	
	public void InizializzaConto() {
		ContoAggiornato = ContoIniziale;
		System.out.println("Saldo iniziale: " + ContoIniziale + " euro");
		
	}
	
	public void EffettuaVersamento() {
		ContoAggiornato = ContoAggiornato + Versamento;
		System.out.println("Versamento: " + Versamento + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
	}
	
	public void EffettuaPrelievo() {
		ContoAggiornato = ContoAggiornato - Prelievo;
		System.out.println("Prelievo: " + Prelievo + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
	}
	
	public void EffettuaInteresse() {
		Interesse = ContoAggiornato + (ContoAggiornato / 100) * 3; 
		System.out.println("Saldo con interesse del 3%: " + Interesse);
	}
	
}
