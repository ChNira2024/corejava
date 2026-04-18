/*
Q)Without using main() method and static block is it possible to print some statements to the console ? 
class Oops 
{
static int i=methodOne();
public static int methodOne()
{
System.out.println("hello i can print");
System.exit(0);
return 10;
}
}
*/

/*
Q)Without using System.out.println() statement is it possible to print some statement to the console ?
Key Differences
-----------------
Aspect---System.out.println()	System.err.println()
Stream---Standard Output (stdout)	Standard Error (stderr)
Purpose---General messages	Error and diagnostic messages
Default---Destination	Console (terminal)	Console (terminal)
Redirection Behavior---Redirected by default	Needs explicit redirection

class Oops 
{
public static void main(String[] args)
{
System.err.println("hello");
}
}

*/

/*
Coupling vs. Cohesion
Coupling: The degree of dependency between different modules.
Cohesion: The degree to which the elements within a single module belong together.
*/


