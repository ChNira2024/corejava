package com.corejava.garbagecoll;
public class TryWithResource implements AutoCloseable 
{
    private String resourceName;

    // Constructor to initialize the resource name
    public TryWithResource(String resourceName) 
	{
        this.resourceName = resourceName;
    }

    // Overriding the close() method from AutoCloseable
    @Override
    public void close() {
        System.out.println("Closing resource: " + resourceName);
    }

    public static void main(String[] args) 
	{
        // Using try-with-resources to automatically close the resource
        try (TryWithResource resource = new TryWithResource("Resource1")) 
		{
            System.out.println("Using resource: " + resource.resourceName);
        }
        System.out.println("End of main method.");
    }
}

/*
Explanation::
=>Declares a class named TryWithResource.Implements AutoCloseable, which allows it to be used in a try-with-resources statement.
=>Defines an instance variable to store the name of the resource.
=>Initializes resourceName when an object is created.
=>Implements the close() method from AutoCloseable.This method is automatically called "when the try-with-resources block ends".
=>Creates an instance of TryWithResource inside try().The try-with-resources feature ensures that close()method is called automatically when the block ends.
=>Prints "Using resource: Resource1" to indicate that the resource is being used.

output::-
Using resource: Resource1
Closing resource: Resource1
End of main method.
*/