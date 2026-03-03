package dtm.data;

import org.testng.annotations.DataProvider;

public final class DangNhapData {
    private DangNhapData() {
    }

    @DataProvider(name = "dangNhap")
    public static Object[][] dangNhap() {
        return new Object[][] {
                // username, password, expectSuccess
                { "standard_user", "secret_sauce", true },
                { "standard_user", "wrong_password", false },
                { "", "secret_sauce", false },
                { "standard_user", "", false }
        };
    }
}
