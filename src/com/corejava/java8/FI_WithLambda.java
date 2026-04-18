/*
**Lambda Expression ::****
=>Lambda expression used for to implment FunctionalInterface.
=>Once we write Lambda expressions to invoke it’s functionality, then FunctionalInterface is required. 
=>We can use FunctionalInterface reference to refer Lambda Expression.
=>Where ever FunctionalInterface concept is applicable there we can use Lambda Expressions

What is Lambda Expression (λ):
=>Lambda Expression is just an anonymous(nameless) function. 
=>That means the function which doesn’t have the name,return type and access modifiers.Lambda Expression also known as anonymous functions or closures.

->If the type of the parameter can be decided by compiler automatically based on the context then we can remove types also.
->The above Lambda expression we can rewrite as (a,b)  sop (a+b);

Conclusions:
1) A lambda expression can have zero or more number of parameters(arguments).
Ex:
() -> sop(“hello”);
(int a ) -> sop(a);
(inta, int b) -> return a+b;

2) Usually we can specify type of parameter.If the compiler expect the type based on the context 
then we can remove type. i.e., programmer is not required.
Ex:
(inta, int b) -> sop(a+b);
(a,b) -> sop(a+b);

3) If multiple parameters present then these parameters should be separated with comma(,).
4) If zero number of parameters available then we have to use empty parameter [ like ()].
Ex:
() -> sop(“hello”);

5) If only one parameter is available and if the compiler can expect the type then we can remove the 
type and parenthesis also.
Ex:
(int a) -> sop(a);
(a)-> sop(a);
A -> sop(a);

6) Similar to method body lambda expression body also can contain multiple statements.if more 
than one statements present then we have to enclose inside within curly braces.if one statement 
present then curly braces are optional.

7) Once we write lambda expression we can call that expression just like a method, for this 
functional interfaces are required.

=============================
Lambda expression can implement an interface with only single abstract method(FunctionalInterface).

*/
package com.corejava.java8;

interface Interf 
{ 
 public int square(int x); 
} 

class FI_WithLambda 
{ 
 public static void main(String[] args) 
 { 
 Interf i = x -> x*x; 
 System.out.println("The Square of 5 is:"+i.square(5)); 
 } 
} 

/*
C:\Users\Niranjana\Desktop\CoreJava>javac FI_WithLambda.java
C:\Users\Niranjana\Desktop\CoreJava>java FI_WithLambda
The Square of 5 is:25
*/