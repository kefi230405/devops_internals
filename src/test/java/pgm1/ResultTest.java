package pgm1;

import org.testng.Assert;
import org.testng.annotations.Test;

public class ResultTest {
	
	@Test
	void testPass() {
		Assert.assertEquals(Result.Display(70), "pass");
	}
	
	@Test
	void testFail() {
		Assert.assertEquals(Result.Display(10), "fail");
	}
	
	@Test
	void testInvalid() {
		Assert.assertEquals(Result.Display(110), "invalid");
	}

}
