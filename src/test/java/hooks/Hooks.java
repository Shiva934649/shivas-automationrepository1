package hooks;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import profoodorderbasepackage.profoodorderbaseclass;

public class Hooks {

    @Before
    public void setup() throws InterruptedException {
        profoodorderbaseclass.launchbrowser();
    }

    @After
    public void tearDown() {
    
        
    }
}
