package constants;

public class AppConstants {

    private AppConstants() {}

    public static final String APP_URL = "https://www.amazon.in";
    public static final String EXPECTED_TITLE = "Amazon";
    public static final String SEARCH_KEYWORD = "Mixer";

    public static final int IMPLICIT_WAIT = 10;
    public static final int EXPLICIT_WAIT = 15;
    public static final int PAGE_LOAD_TIMEOUT = 30;

    public static final String SCREENSHOT_DIR = "screenshots";
    public static final String REPORT_DIR = "reports";
    public static final String EXTENT_REPORT_NAME = "AmazonTestReport";

    public static final String TESTDATA_FILE = "src/test/resources/testdata/MixerSearchData.xlsx";

    public static final String CONFIG_FILE = "src/main/resources/config.properties";
}