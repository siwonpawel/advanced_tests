package suites;

import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Pets Test Suite")
@SelectPackages({ "rest" })
class PetsTestSuite
{
}
