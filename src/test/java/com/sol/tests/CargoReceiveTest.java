package com.sol.tests;
import com.sol.pages.CargoReceivePage;
import com.sol.pages.ExportOperationPage;
import com.sol.utilities.ConfigReader;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

public class CargoReceiveTest extends BaseTest {
// =====================================================
// MAIN TEST EXECUTION
// =====================================================

    @Test
    public void cargoReceiveTest() {

        System.out.println("================================");
        System.out.println("STARTING COMPLETE WORKFLOW");
        System.out.println("================================");


        // =====================================================
        // STEP 1: EXPORT BOOKING
        // =====================================================

        System.out.println(
                "Starting Export Booking Module..."
        );

        ExportBookingTest exportBookingTest =
                new ExportBookingTest();

        String bookingNumber =
                exportBookingTest.createExportBookingWorkflow(
                        driver,
                        serverName
                );


        // Retrieve Transport Mode

        String transportMode =
                BookingContext.getTransportMode(serverName);


        // =====================================================
        // STEP 2: SHIPPING ORDER
        // =====================================================

        System.out.println(
                "Starting Shipping Order Module..."
        );

        new ShippingOrderTest().execute(
                driver,
                serverName,
                bookingNumber,
                transportMode
        );


        // =====================================================
        // STEP 3: CARGO RECEIVE
        // =====================================================

        // ShippingOrderTest automatically executes Cargo Receive
        // when workflow.cargoReceive is true.

        // If disabled, execute Cargo Receive here.

        if (!Boolean.parseBoolean(
                ConfigReader.get("workflow.cargoReceive")
        )) {

            System.out.println(
                    "Starting Cargo Receive Module..."
            );

            execute(
                    driver,
                    serverName,
                    bookingNumber
            );
        }


        System.out.println("================================");
        System.out.println("COMPLETE WORKFLOW FINISHED");
        System.out.println("================================");
    }


// =====================================================
// REUSABLE EXECUTION METHOD
// =====================================================

    public void execute(
            WebDriver driver,
            String server,
            String bookingNumber
    ) {

        if (driver == null) {

            throw new IllegalArgumentException(
                    "WebDriver is null."
            );
        }

        if (bookingNumber == null ||
                bookingNumber.isBlank()) {

            throw new IllegalArgumentException(
                    "Booking Number is empty."
            );
        }


        System.out.println("================================");
        System.out.println("CARGO RECEIVE MODULE");
        System.out.println("Server         : " + server);
        System.out.println("Booking Number : " + bookingNumber);
        System.out.println("================================");


        // =====================================================
        // OPEN CARGO RECEIVE MODULE
        // =====================================================

        ExportOperationPage operationPage =
                new ExportOperationPage(driver);

        operationPage.openCargoReceive();


        // =====================================================
        // CARGO RECEIVE PAGE
        // =====================================================

        CargoReceivePage cargoReceivePage =
                new CargoReceivePage(driver);


        // =====================================================
        // SEARCH BOOKING
        // =====================================================

        cargoReceivePage.searchBooking(
                bookingNumber
        );


        System.out.println(
                "Cargo Receive booking search completed."
        );
    }
}
