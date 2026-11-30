package nov30;

public class Conto {
	public double ContoIniziale;
	public double Versamento;
	public double Interesse;
	public double Prelievo;
	public double ContoAggiornato;
	
	public void InizializzaConto() {
		ContoAggiornato = ContoIniziale;
	}
	
	public void EffettuaVersamento() {
		ContoAggiornato = ContoAggiornato + Versamento;
	}
	
	public void EffettuaPrelievo() {
		ContoAggiornato = ContoAggiornato - Prelievo;
	}
	
	public void EffettuaInteresse() {
		Interesse = ContoAggiornato + (ContoAggiornato / 100) * 3; 
	}
	
	public void Conto1Versamento() {
		System.out.println("Saldo iniziale: " + ContoIniziale + " euro");
		System.out.println("Versamento: " + Versamento + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
	}
	
	public void Conto1Prelievo() {
		System.out.println("Prelievo: " + Prelievo + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
		System.out.println("Saldo con interesse del 3%: " + Interesse);
		System.out.println(" ");
	}
	
	public void Conto2Prelievo() {
		System.out.println("Saldo iniziale: " + ContoIniziale + " euro");
		System.out.println("Prelievo: " + Prelievo + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
	}
	
	public void Conto2Versamento() {
		System.out.println("Versamento: " + Versamento + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato + " euro");
		System.out.println("Saldo con interesse del 3%: " + Interesse);
	}
}
