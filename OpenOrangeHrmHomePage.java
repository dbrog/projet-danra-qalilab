package com.tp;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class OpenOrangeHrmHomePage {
    WebDriver driver;

    @BeforeMethod
    public void setup() {
        //definir le chemin du webdriver
        driver = new ChromeDriver();
        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");

    }

    @Test
    public void userDashboard() {
        //localiser les champs de saisie de l'identifiant et du mot de passe
        //entrer les données sur ces differents champs
        //utilisation d'attente explicite en Java
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        usernameField.sendKeys("Admin");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        passwordField.sendKeys("admin123");

        //cliquer sur le bouton connexion
        WebElement loginToDashboardBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'orangehrm-login-button')]")));
        loginToDashboardBtn.click();

        //attente pendant 10 secondes
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        //Vérifier que l’utilisateur est bien redirigé vers le tableau de bord.
        WebElement dashboard = driver.findElement(By.xpath("//h6[normalize-space()='Dashboard']"));
        Assert.assertTrue(dashboard.isDisplayed(), "L'utilisateur n'est pas redirigé vers le tableau de bord.");
        Assert.assertEquals(dashboard.getText(), "Dashboard");
    }

    @Test
    public void userNoDashboard() {
        //localiser les champs de saisie de l'identifiant et du mot de passe
        //entrer les données incorrectes sur ces differents champs
        //utilisation d'attente explicite en Java
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        usernameField.sendKeys("Admin10");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        passwordField.sendKeys("admin1234");

        //cliquer sur le bouton connexion
        WebElement loginToDashboardBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'orangehrm-login-button')]")));
        loginToDashboardBtn.click();

// ... Dans votre méthode ...

        try {
            WebElement alertDiv = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//div[@class='oxd-alert oxd-alert--error']")));

            if (alertDiv != null) {
                WebElement errorMessage = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='oxd-alert oxd-alert--error']//span[@class='error-message']")));
                String errorText = errorMessage.getText();
                System.out.println("Message d'erreur : " + errorText);
            } else {
                System.err.println("Div d'erreur non trouvé.");
            }
        } catch (NoSuchElementException e) {
            System.err.println("Élément d'erreur introuvable après le délai d'attente. Vérifiez le sélecteur XPath.");
        } catch (Exception e) {
            System.err.println("Une erreur non gérée est survenue : ");
            e.printStackTrace();
        }

    }

    @Test
    public void personnelInformationManagement() {
        //localiser les champs de saisie de l'identifiant et du mot de passe
        //entrer les données sur ces differents champs
        //utilisation d'attente explicite en Java
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement usernameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("username")));
        usernameField.sendKeys("Admin");
        WebElement passwordField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("password")));
        passwordField.sendKeys("admin123");

        //cliquer sur le bouton connexion
        WebElement loginToDashboardBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(@class, 'orangehrm-login-button')]")));
        loginToDashboardBtn.click();

        //cliquer sur le bouton PIM
        WebElement pimBtn = wait
                .until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[href=\"/web/index.php/pim/viewPimModule\"]")));
        pimBtn.click();

        //cliquer sur le bouton Add
        wait.until(d -> d.findElement(By.xpath("//button[normalize-space()='Add']")).isEnabled());
        WebElement addBtn = wait.until(d -> d.findElement(By.xpath("//button[normalize-space()='Add']")));
        addBtn.click();

        //remplir le formulaire
        WebElement firstNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("firstName")));
        firstNameField.sendKeys("Roger");
        WebElement middleNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("middleName")));
        middleNameField.sendKeys("DANRA");
        WebElement lastNameField = wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("lastName")));
        lastNameField.sendKeys("BESKREO");

        //cliquer sur le bouton ajouter
        driver.findElement(By.xpath("//button[@type='submit']")).click();

    }

    @AfterMethod
    public void tearDown(){
        if (driver != null){
            driver.quit();
        }
    }
}