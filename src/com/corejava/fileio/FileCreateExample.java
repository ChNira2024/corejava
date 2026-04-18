package com.corejava.fileio;
import java.io.*;

public class FileCreateExample {
    public static void main(String[] args) {
        File file = new File("newfile.txt");
        try {
            if (file.createNewFile()) {
                System.out.println("File created: " + file.getName());
            } else {
                System.out.println("File already exists.");
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
