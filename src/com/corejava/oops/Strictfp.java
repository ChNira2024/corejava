/*
=>The strictfp keyword is used to enforce strict floating-point calculations, 
meaning that the results of floating-point operations are guaranteed to be the same across all platforms that support Java.

=>Impact on Floating-Point Operations: Floating-point operations may be rounded in a way that complies with the IEEE 754 standard, 
which is a standard for floating-point arithmetic.

=>Limitations: It can only be applied to classes, interfaces, and methods. It does not apply to individual variables.

*/
package com.corejava.oops;

public class Strictfp {

    strictfp class StrictfpTest 
	{
        public void calculate() 
		{
            double result = Math.pow(10, 10); // Exponentiation
            System.out.println("strictfp result: " + result);
        }
    }

    public static void main(String[] args) {
    	Strictfp test = new Strictfp();
        test.new StrictfpTest().calculate();  // Calculate with strictfp
    }
}

/*
output::
strictfp result: 10000000000.0
*/