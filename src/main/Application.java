package main;

import entiities.Account;
import entiities.BusinessAccount;
import entiities.SavingsAccount;

public class Application {

	public static void main(String[] args) {

		Account acc = new Account(1001, "Alex", 0.0); // instaciação de conta comum
		BusinessAccount bacc = new BusinessAccount(1002, "Maria", 0.0, 500.00); // instanciação conta de empressa

		// REALIZANDO O UPCASTING

		Account acc1 = bacc; // realizando o upcasting da minha entidade "BusinessAccount" (que é uma
								// subclasse), atribuindo o valor dela a minha entidade ACCOUNT (que é uma
								// superclasse)

		// REALIZANDO O DOWNCASTING

		BusinessAccount acc2 = (BusinessAccount) acc1; // eu nao posso, converter diretamente a conversao de uma
														// superclass para uma subclass, para que eu possa converter eu
														// devo fazer o casting "manual", como no exemlo

		
		
		Account acc4 = new Account(110, "thales", 1000.0);
		
		acc4.withDraw(200);
		
		System.out.println(acc4.getBalance());
		
		
		SavingsAccount save = new SavingsAccount(111, "thales", 1000.0, 1.1);
		
		save.withDraw(200);
		
		System.out.println(save.getBalance());
		
		BusinessAccount bs = new BusinessAccount(110, "thales", 1000.0, 1.9);
		
		bs.withDraw(200);
		
		System.out.println(bs.getBalance());
		
		
	}
}  
