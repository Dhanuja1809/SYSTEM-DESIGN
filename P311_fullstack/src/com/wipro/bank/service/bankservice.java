package com.wipro.bank.service;

import com.wipro.bank.acc.rdaccount;
import com.wipro.bank.exception.BankValidationException;

public class bankservice {
   public boolean validatedata(int principle,int tenure,int age,String gender)
   { try
   {
	   if(principle>=500&&(gender.equalsIgnoreCase("male")||gender.equalsIgnoreCase("female"))&&(age>1&&age<100))
	   {
		   return true;
	   } else
   {
	   throw new BankValidationException();
   }
   }
   catch(BankValidationException e)
   {
	   System.out.println(e.getMessage());
	   return false;
   }
   }
   public void calculate(float principle,int tenure,int age,String gender)
   {
	   if(validatedata((int)principle, tenure, age, gender))
	   {
		   rdaccount rd=new rdaccount(tenure,principle);
		   rd.setInteger(age, gender);
		    int r=rd.getrateOfInterest();
		    System.out.println(rd.calculateinterest());
		    System.out.println(rd.calculateamountdeposited());
		    System.out.println(rd.calculateMaturityAmount(principle, principle));
	   }
   }
}