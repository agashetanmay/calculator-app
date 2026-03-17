package com.cal;

public class calculator {
	
	public double Add(int numberOne,int numberTwo) {
		
		int result = numberOne + numberTwo;
		System.out.println(numberOne +"+"+ numberTwo);
		return result ;
	}
    public double subtract(int numberOne,int numberTwo) {
		
		int result = numberOne - numberTwo;
		System.out.println(numberOne +"-"+ numberTwo);
		return result ;
	}
    
 public double multiply(int numberOne,int numberTwo) {
		
		int result = numberOne * numberTwo;
		System.out.println(numberOne +"*"+ numberTwo);
		return result ;
	}
	
 public double divide(int numberOne,int numberTwo) {
		if(numberTwo==0) {
			try {
				throw new ArithmeticException();	
			}
			catch(Exception e) {
				System.out.print(e.getMessage());
			}
			
		}
		int result = numberOne / numberTwo;
		System.out.println(numberOne +"/"+ numberTwo);
		return result ;
		
		
	}

}
