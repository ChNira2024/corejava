package com.corejava.java8;
interface Interf2 
{ 
 public int square(int x); 
} 

class Demo implements Interf2 
{ 
 public int square(int x) 
 { 
 return x*x;
 } 
} 
 
class FI_WithoutLambda 
{ 
 public static void main(String[] args) 
 { 
 Interf2 i = new Demo(); 
 System.out.println("The Square of 7 is: " +i.square(7)); 
 } 
} 

/*
=>if an interface contain only one abstract method, such type of interfaces are called functional interfaces and the method is called functional method or 
single abstract method(SAM).
=>Inside functional interface in addition to single Abstract method(SAM) but we write any number of default and static methods.
=>In Java 8 ,SunMicroSystem introduced @FunctionalInterface annotation to specify that the interface is FunctionalInterface.
=>inside FunctionalInterface we can take only one abstract method,if we take more than one abstract method then compiler raise an error message that is called 
we will get compilation error..
=>inside FunctionalInterface we have to take exactly only one abstract method.If we are not declaring that abstract method then compiler gives an error message.
=>If an interface extends FunctionalInterface and child interface doesn’t contain any abstract method then child interface is also FunctionalInterface
=>In the child interface we can define exactly same parent interface abstract method.
=>In the child interface we can’t define any new abstract methods otherwise child interface won’t be 
FunctionalInterface and if we are trying to use @FunctionalInterface annotation then compiler gives an error message.
=>

Some Example of FI:
1) Runnable FI-> It contains only run() method
2) Comparable FI-> It contains only compareTo() metho
3) ActionListener FI-> It contains only actionPerformed()
4) Callable FI-> It contains only call()method

*/