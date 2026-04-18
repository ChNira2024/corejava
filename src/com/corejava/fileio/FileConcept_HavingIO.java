package com.corejava.fileio;
import java.io.*;
class FileConcept_HavingIO
{
	public static void main(String[] args)throws IOException
	{
		//Create a file cricket.txt in present directory ,before create check file is present or not?
		File f=new File("cricket.txt");
		System.out.println(f.exists());//false
		f.createNewFile();
		System.out.println(f.exists());//true
	}
	/*
	public static void main(String[] args)throws IOException
	{
		//Create directory "New Folder" , before create check directory is present or not?
		File f1=new File("New Folder");
		System.out.println(f1.exists());//false
		f1.mkdir();
		System.out.println(f1.exists());//true
	}
	public static void main(String[] args)throws IOException
	{
		// create a directory named with name "sisu" in current working directory and create a file named with abc.txt in that directory. 
		File f2=new File("sisu");
		f2.mkdir();
		File f3=new File("sisu","abc.txt");
		f3.createNewFile();
	}
	public static void main(String[] args)throws IOException
	{
		//Write code to create a file named with demo.txt present in c:\sisu folder. 
		File 4=new File("c:\\sisu","demo.txt");
		f4.createNewFile();
	}
	
	public static void main(String[] args)throws IOException
	{
		//Write a program to display the total number of files ae present in directories present in c:\\sisu. 
		int count=0;
		File f5=new File("c:\\sisu");
		String[] s=f5.list();
		for(String s1=s) 
		{
		count++;
		System.out.println(s1);
		}
		System.out.println("total number : "+count);
	}
	public static void main(String[] args)throws IOException
	{
		//Write a program to display the total number of .txt file is present in directories present in c:\\sisu. 
		int count=0; 
		File f=new File("c:\\sisu"); 
		String[] s=f.list(); 
		for(String s1=s) 
		{ 
			File f1=new file(f,s1); 
			if(f1.isFile()) 
			{ 
				count++; 
				System.out.println(s1); 
			} 
		} 
		System.out.println("total number : "+count);
	}
	public static void main(String[] args)throws IOException
	{
		//Write a program to display the number of directory present in directories present in c:\\sisu. 
		int count=0; 
		File f=new File("c:\\sisu"); 
		String[] s=f.list(); 
		for(String s1=s) 
		{ 
			File f1=new file(f,s1); 
			if(f1.isDirectory()) 
			{ 
				count++; 
				System.out.println(s1); 
			} 
		} 
		System.out.println("total number : "+count);
	}
	
	
	*/
		

	
}
