package com.corejava.fileio;

import java.io.*;

class FileWriterDemo 
{
    public static void main(String[] args) throws IOException 
	{
        File file = new File("cricket.txt"); // Create File object
        
		if (!file.exists()) 
		{ // Check if file exists
            file.createNewFile(); // Create the file if not exists
            System.out.println("File created: " + file.getName());
        }

        FileWriter fw = new FileWriter(file, true); // Append mode (true)
        fw.write("\nNew Line Added!");
		fw.write(99);//adding a single character
		fw.write("haran\nsoftware solutions");
		fw.write("\n");
		char[] ch={'a','b','c'};
		fw.write(ch);
		fw.write("\n");
		fw.flush();
        fw.close(); // Close the FileWriter
        System.out.println("Data written successfully.");
		
     
    }
}

/*
Output:
------
File created: cricket.txt
Data written successfully.


Explanation::
The main problem with FileWriter is we have to insert line separator manually , 
which is difficult to the programmer. ('\n')
 And even line separator varing from system to system.
*/