package com.codegnan.multithreading;

public class NumberPrinterDemo {

	public static void main(String[] args) {
		NumberPrinter thread1=new NumberPrinter("counter-A",1,5);
		NumberPrinter thread2=new NumberPrinter("counter-B",10,15);
		NumberPrinter thread3=new NumberPrinter("counter-C",100,105);
		System.out.println("Thread Information before starting");
		thread1.printThreadInfo();
		thread2.printThreadInfo();
		thread3.printThreadInfo();
		System.out.println("Starting All Thread ");
		thread1.start();
		thread2.start();
		thread3.start();
		}

}
