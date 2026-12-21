package atm;
import bankBackend.bankBackend;

public class Atm {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		bankBackend Darius = new bankBackend("Darius");
		
		Darius.showAccount();
		
		System.out.println("==============================================================================");

		System.out.println(bankBackend.account);
		
		System.out.println("==============================================================================");
		
		Darius.depositMoney(320);
		
		System.out.println("==============================================================================");
		
		Darius.withdrawMoney(320);
		
		System.out.println("==============================================================================");

		Darius.showAccount();
		
		System.out.println("==============================================================================");

		bankBackend Manolo = new bankBackend("Manolo");
		
		Manolo.showAccount();
		
		System.out.println("==============================================================================");
		
		System.out.println(bankBackend.account);

	}

}
