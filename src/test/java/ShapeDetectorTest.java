import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.jupiter.api.Assertions;

public class ShapeDetectorTest {

    ShapeDetector shapeDetector = null;
    String shape = "";

    @Given("I have an object with shape {string}")
    public void i_have_an_object_with_shape(String string) {
        // Write code here that turns the phrase above into concrete actions
        shapeDetector = new ShapeDetector();
        shape = shapeDetector.detectShape(4); // Example for a quadrilateral
    }

    @When("I check the shape of the object")
    public void iCheckTheShapeOfTheObject() {
        // Write code here that turns the phrase above into concrete actions
        Assertions.assertEquals("Quadrilateral", shape);
    }

    @Then("the shape should be {string}")
    public void theShapeShouldBe(String string) {
        // Write code here that turns the phrase above into concrete actions

    }

}
