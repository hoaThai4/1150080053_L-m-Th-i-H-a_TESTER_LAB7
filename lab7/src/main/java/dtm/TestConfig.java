package dtm;

public final class TestConfig {
    private TestConfig() {
    }

    // TODO: đổi URL theo hệ thống bạn test
    public static final String BASE_URL = System.getProperty("baseUrl", "https://www.saucedemo.com/");
}
