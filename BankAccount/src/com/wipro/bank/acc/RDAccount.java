package com.wipro.bank.acc;

public class RDAccount extends Account{

	public RDAccount(int tenure,float principal) {
		
	}
	
	public float calculateAmountDepoisted() {
		return principal*tenure*12;
	}
	
	public float calculateInterst() {
		tenure=tenure/12;
		float interst = -1;
		for(int i=tenure;i>0;i--) {
			interst=(float) (principal*(Math.pow((1+rateOfInterst/4), 4*i)-1));
		}  
		return interst;
			
	}
}
