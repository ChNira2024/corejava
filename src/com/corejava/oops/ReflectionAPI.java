package com.corejava.oops;
import java.lang.reflect.Field;
class Example {
    private String hiddenField = "Secret Data";
}

public class ReflectionAPI {
    public static void main(String[] args) throws Exception {
        Example obj = new Example();
        Field field = Example.class.getDeclaredField("hiddenField");
        field.setAccessible(true);
        System.out.println("Hidden Field Value: " + field.get(obj));
    }
}

/*
***output***

C:\Users\Niranjana\Desktop\CoreJava>java ReflectionAPI
Hidden Field Value: Secret Data

C:\Users\Niranjana\Desktop\CoreJava>

*/