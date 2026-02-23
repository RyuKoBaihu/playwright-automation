package config;

import com.microsoft.playwright.*;

public class PlaywrightFactory {

    private static ThreadLocal<Playwright> playwrightThread = new ThreadLocal<>();
    private static ThreadLocal<Browser> browserThread = new ThreadLocal<>();

    public static Browser getBrowser() {
        if (browserThread.get() == null) {
            Playwright playwright = Playwright.create();
            playwrightThread.set(playwright);

            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions()
                            .setHeadless(true)
                            .setArgs(java.util.List.of("--disable-dev-shm-usage"))
            );
            browserThread.set(browser);
        }
        return browserThread.get();
    }

    public static BrowserContext getContext() {
        return getBrowser().newContext(
                new Browser.NewContextOptions()
                        .setViewportSize(1920, 1080)
        );
    }


    public static void cleanup() {

        if (browserThread.get() != null) {
            browserThread.get().close();
            browserThread.remove();
        }

        if (playwrightThread.get() != null) {
            playwrightThread.get().close();
            playwrightThread.remove();
        }
    }
}
