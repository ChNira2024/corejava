package com.corejava.fileio;
import java.io.*;

public class FileRead_UsingBufferedReader
{
    public static void main(String[] args) 
	{
        try (BufferedReader br = new BufferedReader(new FileReader("example.txt"))) 
		{
            String line;
            while ((line = br.readLine()) != null) 
			{
                System.out.println(line);
            }
        } catch (IOException e) 
		{
            e.printStackTrace();
        }
    }
}
