package actions;

import com.microsoft.playwright.Page;
import pages.YourCartPage;

public class BuyItemActions {

    private final YourCartPage cartPage;

    public BuyItemActions(Page page) {
        this.cartPage = new YourCartPage(page);
    }



}
