
package com.corejava.fileio;
import java.io.*;
class BufferedWriterDemo
{
	public static void main(String[] args)throws IOException
	{
		FileWriter fw=new FileWriter("newfile.txt");
		BufferedWriter bw=new BufferedWriter(fw);
		bw.write(100); //internally convert bw.write(String.valueOf(100));This will write the string "100" to the file instead of the character d (ASCII value)
		bw.newLine();
		char[] ch={'a','b','c','d'};
		bw.write(ch);
		bw.newLine();
		bw.write("SaiCharan");
		bw.newLine();
		bw.write("software solutions");
		bw.flush();
		bw.close();
	}
}
/*
output::-
----------
d
abcd
SaiCharan
software solutions

Note :When ever we are closing BufferedWriter automatically underlying writer will be closed and we are not close explicitly. 
*/