package com.corejava.java8;

class Example 
{
    private String message;
    private String name;
    private int age;
    
    Example(String message) 
	{
        this.message = message;
    }

    
    public Example() 
    {
    	
        this.message = "Example object created!";
    }
    
    public String getMessage() 
    {
        return message;
    }
    
    Example(String name, int age) 
   	{
           this.name = name;
           this.age = age;
     }

    public void displayMessage() 
	{
        System.out.println("Message: " + message);
    }
    
     public void displayDetails() 
   	 {
           System.out.println("Name: " + name + ", Age: " + age);
     }
}

