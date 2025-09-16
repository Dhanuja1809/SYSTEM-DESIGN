package com.wipro.bank.acc;

public abstract class account {
  protected int tenure;
  private float priniciple;
  protected float rateOfInterest;
  public void setInteger(int age,String gender)
  {
	 if(gender.equals("male")&&age<60)
	 {
		 this.rateOfInterest=9.8f;
	 }
	 else
	 {
		 this.rateOfInterest=10.5f;
	 }
	 if(gender.equals("female")&&age<58)
	 {
		 this.rateOfInterest=10.5f;
	 }
	 else
	 {
		 this.rateOfInterest=10.8f;
	 }
  }
  public float calculateMaturityAmount(float totalPrincipleDeposited,float Maturityinterest)
  {
	  return totalPrincipleDeposited+ Maturityinterest;
  }
  abstract float calculatedinterest();
  abstract float calculatedAmountDeposited();
  
}