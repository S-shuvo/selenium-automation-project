package com.sol.pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class CargoReceivePage extends BasePage {
// =====================================================
// CONSTRUCTOR
// =====================================================

    public CargoReceivePage(WebDriver driver) {

        super(driver);
    }


// =====================================================
// LOCATORS
// =====================================================

// Booking Search Field

    private final By bookingNoField =
            By.id("txtBookingNo");


// Search Button

    private final By searchButton =
            By.id("btnSearchSo");


// =====================================================
// SEARCH BOOKING
// =====================================================

    public void searchBooking(String bookingNumber) {

        // Enter Booking Number

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        bookingNoField
                )
        ).clear();

        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        bookingNoField
                )
        ).sendKeys(bookingNumber);


        // Click Search Button

        wait.until(
                ExpectedConditions.elementToBeClickable(
                        searchButton
                )
        ).click();


        System.out.println(
                "Cargo Receive Booking Search: " + bookingNumber
        );
    }

}
