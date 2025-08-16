package com.x.runners;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        plugin = {"html:target/cucumber-reports.html", //cucumber html reports
                "rerun:target/rerun.txt", //failed tests
                "me.jvt.cucumber.report.PrettyReports:target/cucumber"}, //pretty reports
        features = "src/test/resources/features" , //path from content root
        glue = "com/x/step_definitions", //path from source root
        tags = "@wip",
        dryRun = false,
        publish = true //generating a report with public link
)

public class CukesRunner {

}
