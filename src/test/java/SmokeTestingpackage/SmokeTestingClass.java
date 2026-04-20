package SmokeTestingpackage;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/feature",   // ✅ FIXED PATH
    glue = "profoodorderstepdefinationspackage",
    tags = "@smoke",
    plugin = {
        "pretty",
        "html:target/smoke-report.html"
    },
    monochrome = true
)
public class SmokeTestingClass extends AbstractTestNGCucumberTests {
}
