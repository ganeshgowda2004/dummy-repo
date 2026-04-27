package pgm1;
import org.testng.Assert;
import org.testng.annotations.Test;

import lab1.Result;

public class ResultTest {
	@Test
	public void testPass() {
		Assert.assertEquals(Result.display(55), "Pass");
	}
	@Test
	public void testFail() {
		Assert.assertEquals(Result.display(30), "Fail");
	}
	@Test
	public void testInvalid() {
		Assert.assertEquals(Result.display(-5), "Invalid");
	}
}
