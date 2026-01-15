package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	features="src\\test\\resources\\Features",glue= {"StepDefinations"}, 
	plugin = {"pretty", "html:target/CucumberReport1.html"},
    monochrome = true
		
)

public class TestRunner extends AbstractTestNGCucumberTests{
	
	
}