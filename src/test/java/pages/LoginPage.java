package pages;

import com.microsoft.playwright.Page;

public class LoginPage {

    private final Page page;

    public static String FIRST_URL = "https://www.saucedemo.com/";
    public static String ID_USERNAME = "#user-name";
    public static String ID_PASSWORD = "#password";
    public static String ID_BUTTON = "#login-button";
    public static String VISIBLE_TEXT_VALIDATION = "Swag Labs";


    public LoginPage(Page page) {
        this.page = page;
    }

    public void open() {
        page.navigate(FIRST_URL);
    }

    public void loginInsertions(String user, String pass) {
        page.fill(ID_USERNAME, user);
        page.fill(ID_PASSWORD, pass);
        page.click(ID_BUTTON);
    }

    public boolean isLogged() {
        return page.getByText(VISIBLE_TEXT_VALIDATION).isVisible();
    }

    public void login(String user, String pass) {
        open();
        loginInsertions(user, pass);
        isLogged();
    }

}
