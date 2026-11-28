package batchTesting;

import org.testng.ITestContext;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.Test;

public class Invocation_Count_Demo {

@Test(invocationCount=5)
	public void testmethod1(ITestContext context)
	{
	int currentinvocation1=context.getAllTestMethods()[0].getCurrentInvocationCount();
		System.out.println("Test method1....");
		System.out.println("excecuting:"+currentinvocation1);
		if (currentinvocation1==4)
	    System.out.println("\n====== End of TestClass One ======\n");
	}


@Test(invocationCount=6)
public void testmethod2(ITestContext context)
{
	int currentinvocation2=context.getAllTestMethods()[1].getCurrentInvocationCount();
	System.out.println("Test method2....");
	System.out.println("excecuting:"+currentinvocation2);
	if (currentinvocation2==5)
	    System.out.println("\n====== End of TestClass Two ======\n");
	
}

}