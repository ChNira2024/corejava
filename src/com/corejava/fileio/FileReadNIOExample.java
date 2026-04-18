package com.corejava.fileio;
import java.nio.file.*;
import java.io.IOException;

public class FileReadNIOExample 
{
    public static void main(String[] args) 
	{
        try {
            Path path = Paths.get("newfile.txt");
            Files.lines(path).forEach(System.out::println);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
