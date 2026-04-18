/*
=>With strictfp: The result is strictly controlled by the IEEE 754 standard, and the floating-point calculation produces a consistent result across all platforms.
Here, the result is exactly 10000000000.0.
=>Without strictfp: The result might be slightly different on different platforms due to platform-specific optimizations in floating-point operations. 
The result here might show as 10000000000.000002, which is a very small difference, but it can vary based on the underlying system and JVM.
*/
package com.corejava.oops;

public class NonStrictfp 
{

    class NonStrictfpTest 
	{
        public void calculate() 
		{
            double result = Math.pow(10, 10); // Exponentiation
            System.out.println("non-strictfp result: " + result);
        }
    }

    public static void main(String[] args) {
    	NonStrictfp test = new NonStrictfp();
        test.new NonStrictfpTest().calculate();  // Calculate without strictfp
    }
}

/*
output:non-strictfp result: 10000000000.000002
*/