package com.wipro.bank.acc;

public class rdaccount extends account {
  private float principle;
  public rdaccount(int tenure,float principle)
  {
	  this.tenure=tenure;
	  this.principle=principle;
  }
  public float calculateamountdeposited()
  {
	  return principle*tenure*12;
  }
  public float calculateinterest()
  {
	  int totalmonths=tenure*12;
	  int n=4;
	  float r=rateOfInterest/100;
	  float compoundInterest=0.0f;
	  for(int i=1;i<=totalmonths;i++)
	  {
		  float t=(float)(totalmonths-i+1)/12.0f;
		  compoundInterest+=(float)(principle*(Math.pow(1+r/n,n*t)-1));
	  }
	  return (float)compoundInterest;
  }
  @Override
  float calculatedinterest() {
	// TODO Auto-generated method stub
	return 0;
  }
  @Override
  float calculatedAmountDeposited() {
	// TODO Auto-generated method stub
	return 0;
  }
  public int getrateOfInterest() {
	// TODO Auto-generated method stub
	return 0;
  }
}