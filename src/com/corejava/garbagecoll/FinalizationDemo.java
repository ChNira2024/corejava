package com.corejava.garbagecoll;
class FinalizationDemo 
{
    private String resourceName;

    public FinalizationDemo(String resourceName) 
	{
        this.resourceName = resourceName;
    }

    @Override
    protected void finalize() throws Throwable {
        System.out.println("Finalizing resource: " + resourceName);
    }

    public static void main(String[] args) 
	{
        FinalizationDemo obj1 = new FinalizationDemo("Resource1");
        FinalizationDemo obj2 = new FinalizationDemo("Resource2");

        // Nullifying references to make objects eligible for GC
        obj1 = null;
        obj2 = null;

        // Requesting garbage collection (may or may not run immediately)
        System.gc();

        // Delay to allow GC to run (not guaranteed)
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("End of main method.");
    }
}

/*
Eplanation::-
Creates objects (obj1 and obj2).
Overrides finalize() to print a message when an object is garbage collected.
Sets references to null, making them eligible for garbage collection.
Calls System.gc(); to request garbage collection (not guaranteed to run immediately).
Waits (Thread.sleep(1000)) to give the garbage collector time to run.
If GC runs, it will invoke finalize(), printing:
Finalizing resource: Resource1
Finalizing resource: Resource2

notes::
System.gc(); we requests for garbage collection but it doesn't guarantee execution of finalize().
finalize() is slow and unreliable, so it's deprecated in Java 9 and removed in Java 18.
Use try-with-resources (AutoCloseable) instead for resource management.

output::-
Finalizing resource: Resource1
Finalizing resource: Resource2
End of main method.
*/

