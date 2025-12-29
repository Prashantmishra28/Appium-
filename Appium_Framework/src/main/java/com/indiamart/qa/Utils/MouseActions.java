package com.indiamart.qa.Utils;

import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.interactions.Sequence;

import java.time.Duration;
import java.util.Arrays;

public class MouseActions {
    private final AndroidDriver driver;

    public MouseActions(AndroidDriver driver) {
        this.driver = driver;
    }

    public void hoverOverElement(WebElement element) {
        PointerInput mouse = new PointerInput(PointerInput.Kind.MOUSE, "mouse");
        Sequence sequence = new Sequence(mouse, 1);

        sequence.addAction(mouse.createPointerMove(
                Duration.ofMillis(300),
                PointerInput.Origin.viewport(),
                element.getLocation().getX() + (element.getSize().getWidth() / 2),
                element.getLocation().getY() + (element.getSize().getHeight() / 2)
        ));

        driver.perform(Arrays.asList(sequence));
    }

    public void rightClick(WebElement element) {
        PointerInput mouse = new PointerInput(PointerInput.Kind.MOUSE, "mouse");
        Sequence sequence = new Sequence(mouse, 1);

        sequence.addAction(mouse.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(),
                element.getLocation().getX(),
                element.getLocation().getY()));

        sequence.addAction(mouse.createPointerDown(PointerInput.MouseButton.RIGHT.asArg()));
        sequence.addAction(mouse.createPointerUp(PointerInput.MouseButton.RIGHT.asArg()));

        driver.perform(Arrays.asList(sequence));
    }

    public void doubleClick(WebElement element) {
        PointerInput mouse = new PointerInput(PointerInput.Kind.MOUSE, "mouse");
        Sequence sequence = new Sequence(mouse, 1);

        sequence.addAction(mouse.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(),
                element.getLocation().getX(),
                element.getLocation().getY()));

        sequence.addAction(mouse.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(mouse.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        sequence.addAction(mouse.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        sequence.addAction(mouse.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Arrays.asList(sequence));
    }

    public void tap(WebElement element) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence tap = new Sequence(finger, 1);

        tap.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(),
                element.getLocation().getX() + element.getSize().getWidth()/2,
                element.getLocation().getY() + element.getSize().getHeight()/2));

        tap.addAction(finger.createPointerDown(0));
        tap.addAction(finger.createPointerUp(0));

        driver.perform(Arrays.asList(tap));
    }

    public void longPress(WebElement element, int durationMs) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence longPress = new Sequence(finger, 1);

        longPress.addAction(
                finger.createPointerMove(
                        Duration.ZERO,
                        PointerInput.Origin.viewport(),
                        element.getLocation().getX() + (element.getSize().getWidth() / 2),
                        element.getLocation().getY() + (element.getSize().getHeight() / 2)
                )
        );

        longPress.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        longPress.addAction(new org.openqa.selenium.interactions.Pause(finger, Duration.ofMillis(durationMs)));
        longPress.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));
        driver.perform(Arrays.asList(longPress));
    }

    public void swipe(int startX, int startY, int endX, int endY, int durationMs) {
        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO,
                PointerInput.Origin.viewport(), startX, startY));

        swipe.addAction(finger.createPointerDown(0));
        swipe.addAction(finger.createPointerMove(
                Duration.ofMillis(durationMs),
                PointerInput.Origin.viewport(), endX, endY));

        swipe.addAction(finger.createPointerUp(0));

        driver.perform(Arrays.asList(swipe));
    }

    public void dragAndDrop(WebElement source, WebElement target) {

        int startX = source.getLocation().getX() + source.getSize().width / 2;
        int startY = source.getLocation().getY() + source.getSize().height / 2;

        int endX = target.getLocation().getX() + target.getSize().width / 2;
        int endY = target.getLocation().getY() + target.getSize().height / 2;

        swipe(startX, startY, endX, endY, 700);
    }
}
