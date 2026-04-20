import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

public class regressionclass {

	@CucumberOptions (
	features = "src/test/resources/feature",
	glue     = "profoodorderstepdefinationspackage",
	tags     = "@regression",
	plugin   = {
	"pretty",
	"html:target/rigression-report.html"
	},
	monochrome = true
	)
	public class RegressionTestRunner extends AbstractTestNGCucumberTests{
	}	
	
	
}
	
	
	
	
	
	
	
	
	
	


