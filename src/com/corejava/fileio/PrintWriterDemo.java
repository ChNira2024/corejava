package com.corejava.fileio;
import java.io.*;
class PrintWriterDemo 
{ 
	public static void main(String[] args)throws IOException
	{ 
	FileWriter fw=new FileWriter("cricket.txt"); 
	PrintWriter out=new PrintWriter(fw); 
	out.write(100); 
	out.println(100); 
	out.println(true); 
	out.println('c'); 
	out.println("SaiCharan"); 
	out.flush(); 
	out.close(); 
	} 
}
/*
d
100
true
c
SaiCharan
*/
//using PrintWriter we can write data into a file..and using FileREader and BufferedReader we can read data from file...