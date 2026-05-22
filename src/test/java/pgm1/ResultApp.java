package pgm1;
import org.testng.Assert;
import org.testng.annotations.Test;
public class ResultApp {
	@Test
    public void testPass() {
        Assert.assertEquals(Result.display(55), "pass");
    }

    @Test
    public void testFail() {
        Assert.assertEquals(Result.display(35), "fail");
    }

    @Test
    public void testInvalid() {
        Assert.assertEquals(Result.display(-5), "invalid");
    }
}
