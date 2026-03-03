package dtm.data;

import org.testng.annotations.DataProvider;

public final class GioHangData {
    private GioHangData() {
    }

    @DataProvider(name = "gioHang")
    public static Object[][] gioHang() {
        return new Object[][] {
                { new String[] { "Sauce Labs Backpack" } },
                { new String[] { "Sauce Labs Backpack", "Sauce Labs Bike Light" } }
        };
    }
}
