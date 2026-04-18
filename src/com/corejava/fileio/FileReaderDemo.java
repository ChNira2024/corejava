package com.corejava.fileio;
import java.io.*;

class FileReaderDemo 
{
    public static void main(String[] args) throws IOException 
	{
        File file = new File("cricket.txt"); // Create File object
        if (file.exists()) 
		{ // Check if file exists
            FileReader fr = new FileReader(file);
            int i = fr.read(); 

            while (i != -1) 
			{
                System.out.print((char) i);
                i = fr.read();
            }
            fr.close(); // Close the FileReader
        } 
		else 
		{
            System.out.println("File Not Present");
        }
    }
}

/*
Output:
------

*/