package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import org.testng.Assert;

import java.util.HashMap;
import java.util.Map;

public class YourCartPage {

    private final Page page;

    private final Locator itemNames;
    private final Locator itemPrices;
    private final Locator subtotalLabel;

    public YourCartPage(Page page) {
        this.page = page;
        this.itemNames = page.locator("[data-test='inventory-item-name']");
        this.itemPrices = page.locator("[data-test='inventory-item-price']");
        this.subtotalLabel = page.locator("[data-test='subtotal-label']");
    }

    public Map<String, Double> getItemsNameAndPrice() {
        Map<String, Double> items = new HashMap<>();
        int count = itemNames.count();

        for (int i = 0; i < count; i++) {
            String name = itemNames.nth(i).textContent();
            String priceText = itemPrices.nth(i).textContent();

            if (name != null && priceText != null) {
                items.put(name.trim(), Double.parseDouble(priceText.replace("$", "")));
            }
        }

        return items;
    }

    public void assertItemNameAndPrice(String expectedName, double expectedPrice) {
        Map<String, Double> items = getItemsNameAndPrice();

        Assert.assertTrue(
                items.containsKey(expectedName),
                "Item não encontrado: " + expectedName
        );

        Assert.assertEquals(
                items.get(expectedName),
                expectedPrice,
                0.01,
                "Preço incorreto: " + expectedName
        );
    }

    public void assertSubtotalMatchesItems() {
        Map<String, Double> items = getItemsNameAndPrice();

        double total = items.values().stream().mapToDouble(Double::doubleValue).sum();
        double displayedSubtotal = Double.parseDouble(
                subtotalLabel.textContent().replace("Item total: $", "")
        );

        Assert.assertEquals(total, displayedSubtotal, 0.01);
    }

    public void checkProductsAndPrice() {
        assertItemNameAndPrice("Sauce Labs Backpack", 29.99);
        assertItemNameAndPrice("Sauce Labs Onesie", 7.99);
        assertSubtotalMatchesItems();
    }


}
