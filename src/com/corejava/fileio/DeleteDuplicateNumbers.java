package com.corejava.fileio;
import java.io.*;
import java.util.*;

public class DeleteDuplicateNumbers  
{
    public static void main(String[] args) throws IOException 
	{
       // Input file path
        File inputFile = new File("numbers.txt");
		
        // Temporary file for storing unique numbers
        File tempFile = new File("temp_numbers.txt");

		// Read numbers from the input file
        BufferedReader reader = new BufferedReader(new FileReader(inputFile));
		
		//Writes unique numbers to the temporary file
        PrintWriter writer = new PrintWriter(new FileWriter(tempFile));

		//A HashSet is used to store numbers because it automatically eliminates duplicates.
        Set<Integer> uniqueNumbers = new HashSet<>();
        String line;

        while ((line = reader.readLine()) != null) //The program reads each line from the input file.
		{
            try 
			{
                int number = Integer.parseInt(line.trim()); //It trims whitespace from the line and attempts to convert it to an integer using Integer.parseInt.
                if (uniqueNumbers.add(number)) //If the number is added to the HashSet (not already present), it is written to the temporary file.
				{
                    writer.println(number); //means that the program is writing the value of the variable number to the file
                }
            } catch (NumberFormatException e) 
			{
                System.out.println("Skipping invalid number: " + line);
            }
        }

        reader.close();
        writer.close();

        // Replace the original file with the temp file
        if (inputFile.delete()) {
            tempFile.renameTo(inputFile);
        } else {
            System.out.println("Could not delete the original file.");
        }
    }
}
/*
input(numbers.txt)::
---------------
1
2
2
3
4
4
5
output(numbers.txt)::-
----------------------
1
2
3
4
5

*/