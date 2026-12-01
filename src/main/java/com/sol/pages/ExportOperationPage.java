package com.sol.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class ExportOperationPage extends BasePage {
// =====================================================
// CONSTRUCTOR
// =====================================================

    public ExportOperationPage(WebDriver driver) {

        super(driver);
    }


// =====================================================
// EXPORT OPERATION MENU
// =====================================================

    private final By exportOperationMenu =
            By.xpath("//h3[@id='menu_18']");


// =====================================================
// EXPORT BOOKING SUBMENU
// =====================================================

    private final By exportBookingMenu =
            By.xpath("//a[normalize-space()='Export Booking']");


// =====================================================
// OPEN EXPORT BOOKING
// =====================================================

    public void openExportBooking() {

        // Click Export Operation

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        exportOperationMenu
                )
        ).click();

        System.out.println(
                "Opening Export Booking module..."
        );


        // Click Export Booking

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        exportBookingMenu
                )
        ).click();

        System.out.println(
                "Opening Export Booking page..."
        );
    }


// =====================================================
// SHIPPING ORDER SUBMENU
// =====================================================

    private final By shippingOrderMenu =
            By.xpath("//a[normalize-space()='Create Shipping Order']");


// =====================================================
// OPEN SHIPPING ORDER
// =====================================================

    public void openShippingOrder() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        shippingOrderMenu
                )
        ).click();

        System.out.println(
                "Opening Shipping Order page..."
        );
    }


// =====================================================
// CARGO RECEIVE SUBMENU
// =====================================================

    private final By cargoReceiveMenu =
            By.xpath("//a[normalize-space()='Create Cargo']");


// =====================================================
// OPEN CARGO RECEIVE
// =====================================================

    public void openCargoReceive() {

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        cargoReceiveMenu
                )
        ).click();

        System.out.println(
                "Opening Cargo Receive module..."
        );
    }

}
