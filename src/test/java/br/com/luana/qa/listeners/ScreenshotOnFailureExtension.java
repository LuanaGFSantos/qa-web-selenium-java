
package br.com.luana.qa.listeners;

import br.com.luana.qa.core.DriverFactory;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;

import java.io.ByteArrayInputStream;
import java.util.Optional;

public class ScreenshotOnFailureExtension implements TestWatcher {

    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        byte[] shot = DriverFactory.takeScreenshot();
        if (shot.length > 0) {
            String name = "Screenshot - " + context.getDisplayName();
            Allure.addAttachment(name, new ByteArrayInputStream(shot));
        }
    }

    @Override public void testDisabled(ExtensionContext context, Optional<String> reason) {}
    @Override public void testSuccessful(ExtensionContext context) {}
    @Override public void testAborted(ExtensionContext context, Throwable cause) {}
}
