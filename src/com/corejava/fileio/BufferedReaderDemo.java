package com.corejava.fileio;
import java.io.*;
class BufferedReaderDemo
{
	public static void main(String[] args)throws IOException
	{
		FileReader fr=new FileReader("newfile.txt");
		BufferedReader br=new BufferedReader(fr);
		String line=br.readLine();
		while(line!=null)
		{
			System.out.println(line);
			line=br.readLine();
		}
		br.close();
	}
}

/*
C:\Users\Niranjana\Desktop\CoreJava\FileIO>java BufferedReaderDemo

New Line Added!charan
software solutions
abc
Hello, World!
File I/O in Java is easy.

Note:Whenever we are closing BufferedReader automatically underlying FileReader will be closed it is not required to close explicitly.
=>Even this rule is applicable for BufferedWriter also.

*/
