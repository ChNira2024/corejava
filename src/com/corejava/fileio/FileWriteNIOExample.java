package com.corejava.fileio;
import java.nio.file.*;
import java.io.IOException;
import java.util.List;

public class FileWriteNIOExample 
{
    public static void main(String[] args) 
	{
        try {
            Path path = Paths.get("newfile.txt");
            List<String> lines = List.of("Hello, World!", "File I/O in Java is easy.");
            Files.write(path, lines, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
        } 
		catch (IOException e) 
		{
            e.printStackTrace();
        }
    }
}
