package com.corejava.fileio;
import java.io.*; 
class FileDataMerge
{ 
	public static void main(String[] args)throws IOException 
	{
	PrintWriter pw = new PrintWriter("file3.txt"); 
	BufferedReader br = new BufferedReader(new FileReader("file1.txt")); 
	String line = br.readLine(); //reads the first line from the file.
	while(line!=null) //if line contains string then returns true,else return false
	{ 
	pw.println(line); //writes the current line to file3.txt.
	line = br.readLine(); //reads the next line from the file.
	} 
	br = new BufferedReader(new FileReader("file2.txt")); //reuse 
	line = br.readLine(); 
	while(line!=null) 
	{ 
	pw.println(line); 
	line=br.readLine(); 
	} 
	pw.flush(); //data is written to file3.txt before closing the stream.
	br.close(); 
	pw.close(); 
	} 
}

/*
input(file1.txt):
abc
def

input(file2.txt):
jkl
mno

output(file3.txt):
abc
def
jkl
mno
*/