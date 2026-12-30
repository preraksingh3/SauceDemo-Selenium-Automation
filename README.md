<div align="center">

# 🛒 SauceDemo Selenium Automation

**End-to-end UI test automation of an e-commerce checkout flow**

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Selenium](https://img.shields.io/badge/Selenium-43B02A?style=for-the-badge&logo=selenium&logoColor=white)
![TestNG](https://img.shields.io/badge/TestNG-CD2029?style=for-the-badge)
![POM](https://img.shields.io/badge/Design-Page%20Object%20Model-1F6FEB?style=for-the-badge)

</div>

---

## 📌 About
This project automates login, cart and checkout on [SauceDemo](https://www.saucedemo.com/) using Java, Selenium WebDriver and TestNG, organised with the Page Object Model.

## 🔄 Flow covered
`Login` → `Add to cart` → `Cart` → `Checkout details` → `Overview` → `Order complete`

## ✅ Test cases

| # | Test | What it verifies |
|---|------|------------------|
| 1 | `validLogin` | Valid user reaches the products page |
| 2 | `invalidLogin` | Wrong password shows an error message |
| 3 | `addToCart` | Product is added and the cart page opens |
| 4 | `checkout` | Checkout information page opens |
| 5 | `fillCheckoutDetails` | Customer details lead to the overview page |
| 6 | `completeOrder` | Order success message is shown |

## 🧱 Page classes

| Class | Responsibility |
|-------|----------------|
| `LoginPage` | Log in |
| `ProductsPage` | Add the backpack and open the cart |
| `CartPage` | Start checkout |
| `CheckoutPage` | Enter customer details |
| `OverviewPage` | Finish the order and read the message |

## ▶️ How to run
1. Install a JDK, Google Chrome and Eclipse with the TestNG plugin.
2. Create a Java project and add the Selenium Java library and TestNG.
3. Add the `.java` files from this repository to `src`.
4. Right-click `LoginTestNG.java` → **Run As** → **TestNG Test**.

## 💡 What I learned
- Designing page classes with private locators and public actions
- Writing positive and negative tests with assertions
- Debugging a test failure linked to Chrome's password popup, using `ChromeOptions`

## 👤 Author
**Prerak Kumar Singh**
[GitHub](https://github.com/preraksingh3) · [Portfolio](https://preraksingh3.github.io/prerak-s_portfolio.github.io/)
