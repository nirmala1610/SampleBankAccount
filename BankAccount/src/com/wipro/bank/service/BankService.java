package com.wipro.bank.service;

import com.wipro.bank.acc.RDAccount;
import com.wipro.bank.exception.BankValidationException;

public class BankService{

	public boolean validateData(float principle ,int tenure,int age,String gender) {
		try {
			
			if((principle>500) && (tenure==5 || tenure==10) || (gender.equalsIgnoreCase("male") || gender.equalsIgnoreCase("female") )&& (age<0 && age>100)) {	 
				return true;
			}
			
			throw new BankValidationException();
			
		}
		catch(BankValidationException e){
			return false;
		}
		
	}
	
	public void calculate(float principal,int tenure,int age,String gender) {
		if(validateData(principal,tenure,age,gender)) {
			RDAccount r1=new RDAccount(tenure,principal);
			
			float rateOfInterst=r1.setInterst(age, gender);
			
			System.out.println(r1.calculateInterst());
			System.out.println(r1.calculateAmountDepoisted());
			System.out.println(r1.calculateMaturityAmount(principal, rateOfInterst));
			
		}
		
	}
}
