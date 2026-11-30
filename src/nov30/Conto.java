package nov30;

public class Conto {
	public double ContoIniziale;
	public double Versamento;
	public double Interesse;
	public double Prelievo;
	public double ContoAggiornato1;
	public double ContoAggiornato2;
	
	public void Conto1() {
		System.out.println("Saldo iniziale: " + ContoIniziale + " euro");
		System.out.println("Versamento: " + Versamento + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato1 + " euro");
		System.out.println("Prelievo: " + Prelievo + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato2 + " euro");
		System.out.println("Saldo con interesse del 3%: " + Interesse);
	}
	
	public void Conto2() {
		System.out.println("Saldo iniziale: " + ContoIniziale + " euro");
		System.out.println("Prelievo: " + Prelievo + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato1 + " euro");
		System.out.println("Versamento: " + Versamento + " euro");
		System.out.println("Saldo aggiornato: " + ContoAggiornato2 + " euro");
		System.out.println("Saldo con interesse del 3%: " + Interesse);
	}
}
