package com.Atmconsolebasedapp;

public class ConsolebasedAtm {

	public static void main(String[] args) {

		EncasulationAtm vAtm= new  EncasulationAtm("4455667788", "kishore", "6000000","8899");
		
		
		
		IMplement atm = new IMplement();

        atm.checkBalance();
        atm.deposit(1000);
        atm.withdraw(2000);
        atm.withdraw(6000);
		
		
	}

}
