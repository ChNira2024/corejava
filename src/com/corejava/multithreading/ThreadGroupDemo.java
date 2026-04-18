package com.corejava.multithreading;
class ThreadGroupDemo 
{
	public static void main(String[] args) 
	{
	System.out.println(Thread.currentThread().getThreadGroup().getName());
	System.out.println(Thread.currentThread().getThreadGroup().getParent().getName());
	ThreadGroup pg = new ThreadGroup("Parent Group");
	System.out.println(pg.getParent().getName());
	ThreadGroup cg = new ThreadGroup(pg, "Child Group");
	System.out.println(cg.getParent().getName());
	}
}

/*
C:\Users\Niranjana\Desktop\CoreJava\MultiThreading>javac ThreadGroupDemo.java

C:\Users\Niranjana\Desktop\CoreJava\MultiThreading>java ThreadGroupDemo
main
system
main
Parent Group
*/