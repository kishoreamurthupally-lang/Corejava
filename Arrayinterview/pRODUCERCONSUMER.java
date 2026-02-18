package com.Arrayinterview;


class Employee{
	
	int i=0;
	boolean status=false;
	
	synchronized void put(int i) throws InterruptedException {
		
		while(status) {
			wait();
		}
		
		this.i=i;
		System.out.println("put"+i);
		status=true;
		notify();
		
	}
	
	synchronized void get() throws InterruptedException {
		
		while(!status) {
			wait();
		}
		
		System.out.println("get"+i);
		status=false;
		notify();

		
	}
}

class Producer implements  Runnable{

Employee emp;

	public Producer(Employee e) {

		this.emp=e;
		
		Thread t= new Thread(this,"Producer");
		t.start();

	}

	@Override
	public void run() {
		
		int i=0;
		while(true) {
			try {
				emp.put(i++);
				Thread.sleep(100);

			}catch(InterruptedException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	
}


class Consumer implements  Runnable{

	Employee emp;

	public Consumer(Employee e) {

		this.emp=e;
		
		Thread t= new Thread(this,"Consumer");
		t.start();

	}

	@Override
	public void run() {
		
		while(true) {
			try {
				emp.get();
				Thread.sleep(100);
			}catch(InterruptedException e) {
				System.out.println(e.getMessage());
			}
		}
	}
	
}

public class pRODUCERCONSUMER {

	public static void main(String[] args) {

		Employee e= new Employee();
		
		new Producer(e);
		new Consumer(e);

		
		
	}

}
