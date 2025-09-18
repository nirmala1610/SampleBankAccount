package com.wipro.bank.acc;

public abstract class Account {

	int tenure;
	float principal;
	float rateOfInterst;
	
	public float setInterst(int age,String gender) {
		if(gender.equalsIgnoreCase("male") && age<60) {
			rateOfInterst=9.8f;
		}
		if(gender.equalsIgnoreCase("male") && age>=60) {
			rateOfInterst=10.5f;
		}
		if(gender.equalsIgnoreCase("female") && age<58) {
			rateOfInterst=10.2f;
		}
		if(gender.equalsIgnoreCase("female") && age>=58) {
			rateOfInterst=10.8f;
		}
		
		return rateOfInterst;
	}
	
	public float calculateMaturityAmount(float totalPrincipalDeposited,float maturityInterst) {
		return  totalPrincipalDeposited+maturityInterst;
	}
	
	public abstract float calculateInterst();
	public abstract float calculateAmountDepoisted();  
	
}
