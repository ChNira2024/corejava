/*
=>The native modifier in Java is used to indicate that a method is implemented in native code using a language like C or C++.
=>Native is a modifier applicable only for methods but not for variables and classes.
=>The methods which are implemented in non java are called native methods or foreign methods.

The main objectives of native keyword are:
 To improve performance of the system.
 To use already existing legacy non-java code.
 To achieve machine level communication(memory level - address)
 Pseudo code to use native keyword in java.

*/
package com.corejava.oops;

public class NativeExample {
    // Declare a native method
    public native void printMessage();

    // Load the native library
    static {
        System.loadLibrary("NativeLib");
    }

    public static void main(String[] args) {
        NativeExample example = new NativeExample();
        example.printMessage(); // Call the native method
    }
}

/*
=>Native Method Declaration: The printMessage() method is declared with the native keyword, indicating that its implementation is provided in native code.
=>Loading the Native Library: The System.loadLibrary("NativeLib") call loads the native library named NativeLib. This library contains the implementation 
of the native method.
=>Calling the Native Method: The printMessage() method is called just like any other method, but its execution is handled by the native code.
*/