package testcases;

import org.testng.annotations.Test;
import pageobjects.*;
import pageobjects.CheckoutPage2;

public class CartAndCheckoutTest2 extends utils.BaseTest {

	@Test
	public void addTwoProductsAndPurchase() {

	    System.out.println("Opening website: " + driver.getCurrentUrl());

	    HomePage2 home = new HomePage2(driver);

	    // Add first product
	    ProductPage2 firstProduct = home.clickFirstProduct();
	    firstProduct.addToCart();
	    firstProduct.goToCart();
	    driver.navigate().back();
	    System.out.println("Returned to Home Page");

	    // Add second product
	    ProductPage2 secondProduct = home.clickSecondProduct();
	    secondProduct.addToCart();

	    // Go to cart & proceed to checkout
	    CartPage2 cart = secondProduct.goToCart();
	    CheckoutPage2 checkout = cart.clickProceedToCheckout();

	    // Login
	    checkout.login("qyjinaty@forexzig.com", "Register@8");
	    
	 // Now click the button on checkout page
	    checkout.clickProceedToCheckout();

	    // Billing page proceed
	    checkout.clickBillingProceedToCheckout();

	    // ================== Payment Page ==================
	 // After selecting payment method and entering bank details
	    PaymentPage payment = new PaymentPage(driver);

	    payment.selectPaymentMethod("Bank Transfer")
	           .enterBankName("My Bank")
	           .enterAccountName("John Doe")
	           .enterAccountNumber("123456789");

	    // Click Confirm and verify success
	    OrderSuccessPage success = payment.clickConfirm(); // <-- here
	    if (success.isSuccessMessageDisplayed()) {
	        System.out.println("Order placed successfully!");
	    } else {
	        System.out.println("Order failed.");
	    }

	}

}
