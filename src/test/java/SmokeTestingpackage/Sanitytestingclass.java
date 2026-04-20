package SmokeTestingpackage;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
  features = "src/test/resources/feature",
  glue     = "profoodorderstepdefinationspackage",
  tags     = "@sanity",
  plugin   = {
  "pretty",
  "html:target/sanity-report.html"
  },
  monochrome = true
  )
  public class Sanitytestingclass extends AbstractTestNGCucumberTests{
















	

}
