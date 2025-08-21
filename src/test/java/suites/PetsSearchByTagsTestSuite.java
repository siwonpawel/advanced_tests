package suites;

import org.junit.platform.suite.api.IncludeTags;
import org.junit.platform.suite.api.SelectPackages;
import org.junit.platform.suite.api.Suite;
import org.junit.platform.suite.api.SuiteDisplayName;

@Suite
@SuiteDisplayName("Search pets by tags Test Suite")
@SelectPackages({ "rest" })
@IncludeTags({ "status" })
class PetsSearchByTagsTestSuite
{
}
